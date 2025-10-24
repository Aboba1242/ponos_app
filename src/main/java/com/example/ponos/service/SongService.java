package com.example.ponos.service;

import com.example.ponos.entity.Song;
import com.example.ponos.repository.SongRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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

        return null;
    }
}
