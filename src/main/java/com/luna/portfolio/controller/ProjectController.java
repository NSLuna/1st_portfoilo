package com.luna.portfolio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class ProjectController {

    @GetMapping("/projects")
    public String showProjects(Model model) {
        List<Map<String, String>> projects = new ArrayList<>();

        Map<String, String> p1 = new HashMap<>();
        p1.put("title", "포트폴리오 웹사이트");
        p1.put("author", "홍길동");
        p1.put("desc", "Spring Boot와 Thymeleaf를 활용한 개인 포트폴리오입니다.");
        projects.add(p1);

        Map<String, String> p2 = new HashMap<>();
        p2.put("title", "날씨 정보 앱");
        p2.put("author", "김개발");
        p2.put("desc", "OpenWeather API를 활용한 날씨 조회 웹앱입니다.");
        projects.add(p2);

        model.addAttribute("projects", projects);
        return "projects/list"; // templates/projects/list.html
    }
}
