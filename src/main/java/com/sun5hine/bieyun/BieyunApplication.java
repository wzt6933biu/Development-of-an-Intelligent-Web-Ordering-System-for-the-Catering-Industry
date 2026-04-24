package com.sun5hine.bieyun;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@SpringBootApplication
@ServletComponentScan
public class BieyunApplication {

    public static void main(String[] args) {
        SpringApplication.run(BieyunApplication.class, args);
    }

}
