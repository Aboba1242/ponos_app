package com.example.ponos.controllers.functional;

import com.example.ponos.entity.Commentary;
import com.example.ponos.entity.Song;
import com.example.ponos.entity.User;
import com.example.ponos.service.CommentService;
import com.example.ponos.service.SongService;
import com.example.ponos.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@AllArgsConstructor
public class CommentController {

    private final CommentService commentService;
    private final UserService userService;
    private final SongService songService;

    @PostMapping("/song/{songId}/comment")
    public String addComent(@PathVariable("songId") Long songId,
                            @RequestParam String content,
                            Authentication authentication,
                            RedirectAttributes redirectAttributes) {

        //Проверка на пустоту
        if (content == null || content.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("commentError", "You must enter a comment");
            return "redirect:/song/" + songId;
        }

        //Проверка авторизации
        if (!authentication.isAuthenticated() || authentication == null || authentication.getPrincipal().equals("anonymousUser")) {

            redirectAttributes.addFlashAttribute("commentError", "Войдите, чтобы оставить комментарий");
            return "redirect:/song/" + songId;

        }

        User user = userService.getUserByName(authentication.getName());
        Song song = songService.findById(songId);

        Commentary comment = new Commentary();
        comment.setContent(content);
        comment.setUser(user);
        comment.setSong(song);
        commentService.save(comment);

        return "redirect:/song/" + songId;

    }

}
