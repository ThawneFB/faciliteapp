package br.com.facilite.faciliteapp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Este método cria uma "ponte" direta entre uma URL e um arquivo HTML (view),
     * sem a necessidade de passar por um método de Controller.
     * É perfeito para páginas simples como a nossa de login.
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // Mapeia a URL "/login" diretamente para a view "login".
        // O Thymeleaf vai procurar o arquivo /resources/templates/login.html
        registry.addViewController("/login").setViewName("login");
    }
}