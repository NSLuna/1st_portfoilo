package com.luna.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class HomeController {
    @GetMapping("/home")
    public String home() {
        // 루트 URL 접근 시 /posts 로 리다이렉트
        return "redirect:/posts";
    }
}
