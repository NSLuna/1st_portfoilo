package com.luna.portfolio.controller;


import com.luna.portfolio.entity.Comment;
import com.luna.portfolio.repository.CommentRepository;
import com.luna.portfolio.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor

public class CommentController {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;


    @PostMapping("/posts/{postId}/comments")
    public String addComment(@PathVariable Long postId,
                             @RequestParam String writer,
                             @RequestParam String content) {
        var post = postRepository.findById(postId).orElseThrow();
        var comment = Comment.builder()
                .post(post)
                .writer(writer)
                .content(content)
                .build();
        commentRepository.save(comment);
        return "redirect:/posts/" + postId;
    }
}
