package org.practice.spring.beans;

public class CourseService {

    final CourseRepository courseRepository;
    final NotificationService notificationService;

    public CourseService(CourseRepository courseRepository, NotificationService notificationService) {
        this.courseRepository = courseRepository;
        this.notificationService = notificationService;
    }

    public void publishCourse(String nombre) {
        courseRepository.save(nombre);
        notificationService.sendNotification("El curso " + nombre + " ha sido publicado");
    }

}
