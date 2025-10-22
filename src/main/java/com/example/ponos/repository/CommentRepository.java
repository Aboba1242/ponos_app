package com.example.ponos.repository;

import com.example.ponos.entity.Commentary;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Commentary,Long> {

    List<Commentary> findBySongIdOrderByCreationDateDesc(Long songId);

}
