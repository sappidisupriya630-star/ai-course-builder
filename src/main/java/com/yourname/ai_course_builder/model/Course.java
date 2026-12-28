package com.yourname.ai_course_builder.model;

import jakarta.persistence.*;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String topic;
    private String level;

    @Column(length = 100000)
    private String content;

    public Course() {
    }

    public Course(String topic, String level, String content) {
        this.topic = topic;
        this.level = level;
        this.content = content;
    }

    public Long getId() {
        return id;
    }

    public String getTopic() {
        return topic;
    }

    public String getLevel() {
        return level;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}