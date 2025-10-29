package com.example.ponos.service;

import com.example.ponos.entity.Artist;
import com.example.ponos.repository.ArtistRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class ArtistService {

    private ArtistRepository artistRepository;

    public void save(Artist artist) {
        artistRepository.save(artist);
    }

    public Artist findByName(String name) {
        Optional<Artist> artist = artistRepository.findByName(name);

        return artist.orElse(null);
    }
}
