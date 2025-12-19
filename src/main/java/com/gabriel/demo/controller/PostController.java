package com.gabriel.demo.controller;

import com.gabriel.demo.entity.Comment;
import com.gabriel.demo.entity.Post;
import com.gabriel.demo.repository.CommentRepository;
import com.gabriel.demo.repository.PostRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    public PostController(PostRepository postRepository, CommentRepository commentRepository){
        this.postRepository = postRepository;
        this.commentRepository = commentRepository;
    }

    @PostMapping
    public Post criar(@Valid @RequestBody Post post){
        return postRepository.save(post);
    }

    @GetMapping("/{id}")
    public Post buscar(@PathVariable Long id){
        return postRepository.findById(id).orElseThrow();
    }

    @PostMapping("/{id}/comments")
    public Comment adicionarComentario(@PathVariable Long id, @Valid @RequestBody Comment comment){
        // buscar o post pelo ID
        Post post = postRepository.findById(id).orElseThrow();

        // associar o comentario ao post
        comment.setPost(post);

        //salva e retorna o comentario
        return commentRepository.save(comment);
    }
}
