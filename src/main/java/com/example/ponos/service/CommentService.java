package com.example.ponos.service;

import com.example.ponos.entity.Commentary;
import com.example.ponos.repository.CommentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public Commentary getCommentById(long id){
        Optional<Commentary> commentary = commentRepository.findById(id);

        if (commentary.isPresent()) {
            return commentary.get();
        }
        return new Commentary();
    }

    public List<Commentary> getAllCommentsBySongId(Long songId){
        return commentRepository.findBySongIdOrderByCreationDateDesc(songId);
    }

    public void save(Commentary commentary){
        commentRepository.save(commentary);
    }

}
