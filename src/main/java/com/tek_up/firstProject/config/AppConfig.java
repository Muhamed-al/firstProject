package com.tek_up.firstProject.config;


import com.tek_up.firstProject.Engine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {


    @Bean
    public Engine engine(){
        return new Engine();
    }


}
