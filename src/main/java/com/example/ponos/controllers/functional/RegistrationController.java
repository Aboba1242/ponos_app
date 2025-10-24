package com.example.ponos.controllers.functional;

import com.example.ponos.entity.User;
import com.example.ponos.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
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

    @Autowired
    private final UserService userService;

    @GetMapping("/new")
    public String register(Model model) {
        model.addAttribute("user", new User());
        return "ponos/register/new";
    }

    @PostMapping("/accept")
    public String register(@ModelAttribute("user") User user,
                           @RequestParam("image") MultipartFile file,
                           RedirectAttributes redirectAttributes) {

        if (!file.isEmpty()){
            try {
                String newFileName = userService.getAvatarPathAndSave(file,user);
                user.setPhoto("uploads/media/" + newFileName);

                userService.addUser(user);
                return "redirect:/ponos/main";
            }catch (Exception e){
                e.printStackTrace();
                redirectAttributes.addFlashAttribute("message", "Ошибка сохранения файла");
                return "redirect:/register/new";
            }
        }

        int number = (int) (Math.random() * 4) + 1;
        user.setPhoto("/images/" + number + ".jpg");
        userService.addUser(user);

        return "redirect:/ponos/main";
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
