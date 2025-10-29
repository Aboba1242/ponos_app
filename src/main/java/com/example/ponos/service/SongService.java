package com.example.ponos.service;

import com.example.ponos.entity.Song;
import com.example.ponos.repository.SongRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@AllArgsConstructor
public class SongService {

    private SongRepository songRepository;

    public Song findById(long id) {
        return songRepository.findById(id).orElse(null);
    }

    public Song findByTitle(String title) {
        Optional<Song> song = songRepository.findByTitle(title);

        return song.get();

    }

    public String save(Song song) {
        if (song != null) {
            songRepository.save(song);
            Song updated = findByTitle(song.getTitle());
            return "redirect:/song/" + updated.getId();
        }
        return "redirect:/song/upload";
    }

    public List<Song> searchByTitleOrArtist(String query) {

        if (query == null || query.isBlank()) {
            return List.of();
        }
        String q = query + "*";

        var byTitle = songRepository.searchByTitle(q);
        var byArtist = songRepository.searchByArtist(q);

        return Stream.concat(byTitle.stream(), byArtist.stream())
                .distinct()
                .toList();
    }

    private List<Song> getTenRandomSongs(){
        return null;
    }

}
