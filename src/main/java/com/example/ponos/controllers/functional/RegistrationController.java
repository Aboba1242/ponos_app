package com.example.ponos.controllers.functional;

import com.example.ponos.entity.User;
import com.example.ponos.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/register")
@AllArgsConstructor
public class RegistrationController {

    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @GetMapping("/new")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "ponos/register/new";
    }

    @PostMapping("/accept")
    public String register(@ModelAttribute("user") User user,
                           @RequestParam("image") MultipartFile file,
                           RedirectAttributes redirectAttributes,
                           HttpServletRequest request) {

        // 1) сохраним raw пароль заранее
        String rawPassword = user.getPassword();

        try {
            if (!file.isEmpty()) {
                String newFileName = userService.getAvatarPathAndSave(file, user);
                user.setPhoto("/uploads/media/" + newFileName);
            } else {
                int number = (int) (Math.random() * 4) + 1;
                user.setPhoto("/images/" + number + ".jpg");
            }

            // 2) добавляем пользователя (в сервисе пароль кодируется)
            userService.addUser(user);

            // 3) автоматический логин: используем rawPassword
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(user.getName(), rawPassword);

            Authentication authentication = authenticationManager.authenticate(authToken);

            // 4) сохраняем в контекст и в сессию
            SecurityContextHolder.getContext().setAuthentication(authentication);

            HttpSession session = request.getSession(true);
            session.setAttribute(
                    HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                    SecurityContextHolder.getContext()
            );

            return "redirect:/user/profile";
        } catch (Exception e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("message", "Ошибка регистрации: " + e.getMessage());
            return "redirect:/register/new";
        }
    }

    @PostMapping("/update")
    public String updateUser(@RequestParam String name,
                             @RequestParam String email,
                             @RequestParam(required = false) MultipartFile avatar,
                             @RequestParam(required = false) String newPassword,
                             Principal principal) {
        User user = userService.getUserByName(principal.getName());
        try {

            if (!avatar.isEmpty()){
                String newPhotoPath = userService.getAvatarPathAndSave(avatar,user);
                user.setPhoto("uploads/media/" + newPhotoPath);
            }

            user.setName(name);
            user.setEmail(email);
            if (!newPassword.isEmpty()) user.setPassword(userService.encodePassword(newPassword));

            userService.updateUser(user);
            return "redirect:/user/profile";
        }catch (Exception e){
            return "redirect:/profile";
        }

    }

}
