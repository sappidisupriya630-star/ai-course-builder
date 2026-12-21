package com.yourname.ai_course_builder.controller;

import com.yourname.ai_course_builder.model.Course;
import com.yourname.ai_course_builder.repository.CourseRepository;
import com.yourname.ai_course_builder.service.AiService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientResponseException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final AiService aiService;
    private final CourseRepository courseRepository;

    public CourseController(AiService aiService, CourseRepository courseRepository) {
        this.aiService = aiService;
        this.courseRepository = courseRepository;
    }

    @PostMapping("/generate")
    public Course generate(@RequestBody Map<String, String> request) {
        String topic = request.get("topic");
        String level = request.get("level");
        String prompt = "Create a " + level + " level course on " + topic
                + ". Give a title, 4 modules, and 3 lessons per module.";
        String content = aiService.ask(prompt);
        return courseRepository.save(new Course(topic, level, content));
    }

    @GetMapping
    public List<Course> all() {
        return courseRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> one(@PathVariable Long id) {
        return courseRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/quiz")
    public ResponseEntity<String> quiz(@PathVariable Long id) {
        return courseRepository.findById(id)
                .map(course -> {
                    String prompt = "Based on the course below, create 5 multiple-choice questions. "
                            + "Return ONLY a valid JSON array, with no markdown and no extra text. "
                            + "Format: [{\"question\":\"...\",\"options\":[\"A\",\"B\",\"C\",\"D\"],\"answer\":0}] "
                            + "where answer is the index (0 to 3) of the correct option.\n\n"
                            + course.getContent();
                    String json = aiService.ask(prompt)
                            .replace("```json", "")
                            .replace("```", "")
                            .trim();
                    return ResponseEntity.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body(json);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @ExceptionHandler(RestClientResponseException.class)
    public ResponseEntity<String> handleApiError(RestClientResponseException e) {
        return ResponseEntity.status(e.getStatusCode()).body(e.getResponseBodyAsString());
    }
}