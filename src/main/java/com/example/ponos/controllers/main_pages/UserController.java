package com.example.ponos.controllers.main_pages;

import com.example.ponos.entity.User;
import com.example.ponos.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;

@Controller
@RequestMapping("user")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PreAuthorize("ROLE_USER")
    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        User user = userService.getUserByName(principal.getName());
        model.addAttribute("user", user);
        model.addAttribute("favorites",new ArrayList<>());

        return "ponos/user/profile";
    }

    @PostMapping("/changeRole")
    public String changeRole(Principal principal, @RequestParam String role) {

        userService.changeUserRole(principal.getName(), role);

        return "ponos/user/profile";
    }

}
