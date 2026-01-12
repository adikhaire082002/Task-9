package com.example.SpringTask9.Swagger;


import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.net.URI;

@Component
public class SwaggerConfig implements CommandLineRunner {

    @Override
   //string args is variable no of string argument "3dots are called varargs means parameter can take zero or mare string values"
    public void run(String... args) throws Exception{
        System.setProperty("java.awt.headless", "false");
        String swaggerUrl="http://localhost:8080/swagger-ui/index.html";
    if(Desktop.isDesktopSupported()){
            Desktop.getDesktop().browse(new URI(swaggerUrl));
        }
    }
}
