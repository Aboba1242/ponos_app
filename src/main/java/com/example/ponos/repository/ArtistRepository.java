package com.example.ponos.repository;

import com.example.ponos.entity.Artist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArtistRepository extends JpaRepository<Artist,Long> {


    Optional<Artist> findByName(String name);
}
