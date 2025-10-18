package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NumerosApplication {

    public static void main(String[] args) {
        SpringApplication.run(NumerosApplication.class, args);
    }

    @Bean
    public ServletRegistrationBean<MiServlet> formularioServletRegistration() {
        ServletRegistrationBean<MiServlet> registrationBean = 
                new ServletRegistrationBean<>(new MiServlet(), "/formulario");
        return registrationBean;
    }

    @Bean
    public ServletRegistrationBean<MiServlet2> ordenarServletRegistration() {
        ServletRegistrationBean<MiServlet2> registrationBean = 
                new ServletRegistrationBean<>(new MiServlet2(), "/ordenar");
        return registrationBean;
    }
}