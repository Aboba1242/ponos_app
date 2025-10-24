package com.example.ponos.repository;

import com.example.ponos.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SongRepository extends JpaRepository<Song,Long> {

    Optional<Song> findByTitle(String title);

    Optional<Song> findById(long id);
}
