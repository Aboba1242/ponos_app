package com.example.ponos.controllers.main_pages;

import com.example.ponos.entity.Artist;
import com.example.ponos.entity.Commentary;
import com.example.ponos.entity.Song;
import com.example.ponos.service.ArtistService;
import com.example.ponos.service.CommentService;
import com.example.ponos.service.SongService;
import com.example.ponos.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("song")
@AllArgsConstructor
public class SongController {

    private final SongService songService;
    private final UserService userService;
    private final ArtistService artistService;
    private final CommentService commentService;

    private final Path storageFolder = Paths.get("uploads/audio");

    @GetMapping("/{id}")
    public String song(Model model, @PathVariable long id, Authentication auth) {
        Song song = songService.findById(id);
        if (song == null) return "redirect:/ponos/music/song_not_found";

        model.addAttribute("song",song);

        List<Commentary> comments = commentService.getAllCommentsBySongId(id);
        model.addAttribute("comments", comments);

        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            model.addAttribute("user", userService.getUserByName(auth.getName()));
        }


        return "ponos/music/song";
    }

    @GetMapping("/upload")
    public String upload(Model model) {
        model.addAttribute("song", new Song());
        return "ponos/music/add_song";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("song") Song song,
                       @RequestParam("file") MultipartFile file,
                       @RequestParam("name") String authorName,
                        RedirectAttributes redirectAttributes) {

        if (file == null || file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Файл не выбран");
            return "redirect:/song/upload"; // или куда нужно
        }

        try {
            // формируем уникальное имя файла с оригинальным расширением
            String original = file.getOriginalFilename();
            String ext = "";
            if (original != null && original.contains(".")) {
                ext = original.substring(original.lastIndexOf('.'));
            }

            String randomName = UUID.randomUUID().toString() + ext;
            Path destinationFile = storageFolder.resolve(randomName).normalize().toAbsolutePath();

            // безопасность: убедиться что путь в пределах папки
            if (!destinationFile.getParent().equals(storageFolder.toAbsolutePath())) {
                throw new IllegalStateException("Недопустимый путь сохранения");
            }

            // сохраняем файл
            try (var in = file.getInputStream()) {
                Files.copy(in, destinationFile);
                song.setPath(storageFolder + "\\" + randomName);
            }

            Artist artist = artistService.findByName(authorName);
            song.setArtist(artist);

            // можно сохранить метаданные (title, имя файла) в БД
            songService.save(song);

            return "redirect:/song/" + songService.findByTitle(song.getTitle()).getId();
        } catch (IOException e) {
            e.printStackTrace();
            redirectAttributes.addFlashAttribute("message", "Ошибка сохранения файла");
            return "redirect:/";
        }

    }
}
