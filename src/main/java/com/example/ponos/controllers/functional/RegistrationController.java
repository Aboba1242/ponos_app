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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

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
                           @RequestParam("image") MultipartFile file, RedirectAttributes redirectAttributes) {

        if (!file.isEmpty()){
            try {
                String originalFilename = file.getOriginalFilename();
                String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
                String newFileName = user.getName() + extension;

                Path destination = Path.of("uploads/media").resolve(newFileName).normalize().toAbsolutePath();
                Files.copy(file.getInputStream(), destination);
                user.setPhoto("uploads/media/" + newFileName);

                userService.addUser(user);
                return "redirect:/ponos/main";
            }catch (IOException e){
                e.printStackTrace();
                redirectAttributes.addFlashAttribute("message", "Ошибка сохранения файла");
                return "redirect:/register";
            }
        }

        user.setPhoto("images/" + Math.random() + 1 * 4 + ".jpg");
        userService.addUser(user);

        return "redirect:/ponos/main";
    }

}
