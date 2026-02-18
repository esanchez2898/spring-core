package org.practice.spring.beans;

public class DatabaseCourseRepository implements CourseRepository {
    @Override
    public void save(String nombre) {
        System.out.println("Saving the course " + nombre + " in database...");
    }
}
