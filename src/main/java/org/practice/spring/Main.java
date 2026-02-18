package org.practice.spring;

import org.practice.spring.beans.CourseService;
import org.practice.spring.beans.StatisticsService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext2.xml");

        CourseService courseService = context.getBean(CourseService.class);
        courseService.publishCourse("spring framework");

        StatisticsService statisticsService = context.getBean(StatisticsService.class);
        statisticsService.generateReport();

        context.close();


    }
}
