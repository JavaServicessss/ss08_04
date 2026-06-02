package com.bai4.controller;

import com.bai4.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/watch")
    public String watchLesson(
            @RequestHeader("X-User") String user,
            @RequestParam @Min(value = 1, message = "lessonId must be >= 1") Long lessonId
    ) {
        return lessonService.watchLesson(user, lessonId);
    }
}

