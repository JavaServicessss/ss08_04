package com.bai4.model;

public class LessonVideo {

    private Long id;
    private Long courseId;
    private String videoUrl;
    private Boolean isFree;

    public LessonVideo() {
    }

    public LessonVideo(Long id, Long courseId, String videoUrl, Boolean isFree) {
        this.id = id;
        this.courseId = courseId;
        this.videoUrl = videoUrl;
        this.isFree = isFree;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public Boolean getIsFree() {
        return isFree;
    }

    public void setIsFree(Boolean isFree) {
        this.isFree = isFree;
    }
}

