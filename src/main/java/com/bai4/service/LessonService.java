package com.bai4.service;

import com.bai4.exception.AccessDeniedException;
import com.bai4.exception.ResourceNotFoundException;
import com.bai4.model.LessonVideo;
import org.springframework.stereotype.Service;

@Service
public class LessonService {

    public String watchLesson(String user, Long lessonId) {

        LessonVideo video = findVideoById(lessonId);

        if (video == null) {
            throw new ResourceNotFoundException("Lesson video not found");
        }

        boolean purchased = checkUserPurchasedCourse(user, video.getCourseId());

        if (!video.getIsFree() && !purchased) {
            throw new AccessDeniedException("You have not purchased this course yet.");
        }

        return video.getVideoUrl();
    }

    // giả lập DB
    private LessonVideo findVideoById(Long id) {
        if (id == 105L) {
            LessonVideo v = new LessonVideo();
            v.setId(105L);
            v.setCourseId(10L);
            v.setVideoUrl("https://cdn.video.com/105.mp4");
            v.setIsFree(false);
            return v;
        }
        return null;
    }

    private boolean checkUserPurchasedCourse(String user, Long courseId) {
        return false; // giả lập chưa mua
    }
}

