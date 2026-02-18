package org.lecture.spring;

import org.lecture.spring.beans.OrderService;
import org.lecture.spring.beans.ReportService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        // 1. Arrancar el contenedor de Spring cargando el XML
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // --- Prueba Tema 4.3 (Constructor) ---
        System.out.println("--- Probando OrderService (Constructor Injection) ---");
        OrderService orderService = context.getBean(OrderService.class);
        orderService.processOrder("Laptop", 999.99);

        // --- Prueba Tema 4.4 (Setter) ---
        System.out.println("\n--- Probando ReportService (Setter Injection) ---");
        ReportService reportService = (ReportService) context.getBean("reportService");
        reportService.generateReport();

        // Cerrar el contexto (buena práctica)
        ((ClassPathXmlApplicationContext) context).close();
    }
}
