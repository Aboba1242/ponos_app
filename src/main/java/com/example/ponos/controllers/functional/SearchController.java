package com.example.ponos.controllers.functional;

import com.example.ponos.entity.Song;
import com.example.ponos.service.AuthCheckService;
import com.example.ponos.service.SongService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@AllArgsConstructor
public class SearchController {

    private final SongService songService;
    private final AuthCheckService checkService;

    @GetMapping("/search")
    public String search(@RequestParam("query") String query, Model model) {

        List<Song> results = songService.searchByTitleOrArtist(query);
        model.addAttribute("results", results);
        model.addAttribute("query", query);
        checkService.checkAuth(model);

        return "ponos/search/searchResults";

    }
}
