package com.yourname.ai_course_builder.controller;

import com.yourname.ai_course_builder.model.Video;
import com.yourname.ai_course_builder.repository.CourseRepository;
import com.yourname.ai_course_builder.repository.VideoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses/{courseId}/videos")
public class VideoController {

    private final VideoRepository videoRepository;
    private final CourseRepository courseRepository;

    public VideoController(VideoRepository videoRepository, CourseRepository courseRepository) {
        this.videoRepository = videoRepository;
        this.courseRepository = courseRepository;
    }

    @PostMapping
    public ResponseEntity<Video> add(@PathVariable Long courseId, @RequestBody Video video) {
        if (!courseRepository.existsById(courseId)) {
            return ResponseEntity.notFound().build();
        }
        video.setCourseId(courseId);
        return ResponseEntity.ok(videoRepository.save(video));
    }

    @GetMapping
    public List<Video> list(@PathVariable Long courseId) {
        return videoRepository.findByCourseId(courseId);
    }

    @DeleteMapping("/{videoId}")
    public ResponseEntity<Void> delete(@PathVariable Long videoId) {
        videoRepository.deleteById(videoId);
        return ResponseEntity.noContent().build();
    }
}