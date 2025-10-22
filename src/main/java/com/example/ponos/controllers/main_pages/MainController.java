package com.example.ponos.controllers.main_pages;

import com.example.ponos.service.AuthCheckService;
import com.example.ponos.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("ponos")
@AllArgsConstructor
public class MainController {

    private UserService userService;
    private AuthCheckService checkService;

    @GetMapping("/main")
    public String mainPage(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getPrincipal().equals("anonymousUser")) {
            model.addAttribute("user", userService.getUserByName(auth.getName()));
        }

        return "ponos/main";
    }

}
