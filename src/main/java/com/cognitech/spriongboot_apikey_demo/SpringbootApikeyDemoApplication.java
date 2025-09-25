package com.cognitech.spriongboot_apikey_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = { SecurityAutoConfiguration.class, UserDetailsServiceAutoConfiguration.class })
public class SpringbootApikeyDemoApplication
{
    public static void main(String[] args)
    {
        //--- Usage: curl -I --location -X GET http://localhost:8080/home --header "API-KEY: ..." --header "API-SECRET: ..."
        SpringApplication.run(SpringbootApikeyDemoApplication.class, args);
    }

}
