package com.example.ponos.repository;

import com.example.ponos.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SongRepository extends JpaRepository<Song,Long> {

    Optional<Song> findByTitle(String title);

    Optional<Song> findById(long id);

    @Query(value = """
    SELECT s.* FROM songs s
    WHERE MATCH(s.title) AGAINST(:q IN BOOLEAN MODE)
    """, nativeQuery = true)
    List<Song> searchByTitle(@Param("q") String q);


    @Query(value = """
    SELECT s.* FROM songs s
    JOIN artists a ON s.artist_id = a.id
    WHERE MATCH(a.name) AGAINST(:q IN BOOLEAN MODE)
    """, nativeQuery = true)
    List<Song> searchByArtist(@Param("q") String q);



}
