package com.gkfcsolution.springboot_jacoco_test_coverage;

/**
 * Created on 2025 at 10:53
 * File: null.java
 * Project: springboot_JaCoCo_test_Coverage
 *
 * @author Frank GUEKENG
 * @date 06/10/2025
 * @time 10:53
 */
public class Message {
    public String getMessage(String name){
        StringBuilder stringBuilder = new StringBuilder();
        if (name == null || name.trim().length() == 0){
            stringBuilder.append("Please provide a name!");
        } else {
            stringBuilder.append("Hello " + name + "!");
        }

        return stringBuilder.toString();
    }
}
