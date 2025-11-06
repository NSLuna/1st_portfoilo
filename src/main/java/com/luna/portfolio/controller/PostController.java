package com.luna.portfolio.controller;

import com.luna.portfolio.entity.Post;
import com.luna.portfolio.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class PostController {

    private final PostRepository postRepository;

    // 게시글 목록
    @GetMapping("/posts")
    public String list(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "posts/list";
    }

    // 글쓰기 폼
    @GetMapping("/posts/new")
    public String createForm(Model model) {
        model.addAttribute("post", new Post());
        return "posts/form";
    }

    // 글 등록 처리
    @PostMapping("/posts")
    public String save(@ModelAttribute Post post) {
        postRepository.save(post);
        return "redirect:/posts";
    }

    // 상세 보기 (일반 HTML 렌더링용)
    @GetMapping("/posts/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Post post = postRepository.findById(id).orElseThrow();
        model.addAttribute("post", post);
        return "posts/detail";
    }

    // ✅ 게시글 JSON 데이터 (팝업용 AJAX)
    @GetMapping("/posts/{id}/json")
    @ResponseBody
    public Post getPostJson(@PathVariable Long id) {
        return postRepository.findById(id).orElseThrow();
    }
}
