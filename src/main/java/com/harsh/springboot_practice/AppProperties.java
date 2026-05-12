package com.harsh.springboot_practice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AppProperties {

    @Value("${app.name}")
    private String appName;

    @Value("${app.version}")
    private String appVersion;

    @Value("${app.max.users}")
    private int maxUsers;

    public void printProperties(){
        System.out.println("App name: "+ appName);
        System.out.println("App version: "+appVersion);
        System.out.println("Maximum users: "+maxUsers);
    }
}
