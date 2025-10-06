package com.gkfcsolution.springboot_jacoco_test_coverage;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Created on 2025 at 10:56
 * File: JUnit5 Test Class.java.java
 * Project: springboot_JaCoCo_test_Coverage
 *
 * @author Frank GUEKENG
 * @date 06/10/2025
 * @time 10:56
 */
class MessageTest {

    @Test
    void testNameDaily() {
        Message message = new Message();
        Assertions.assertEquals("Hello Frank Guekeng!", message.getMessage("Frank Guekeng"));
    }
    @Test
    void testNameBlank(){
        Message message = new Message();
        assertEquals("Please provide a name!", message.getMessage(""));
    }
    @Test
    void testNameNull(){
        Message message = new Message();
        assertEquals("Please provide a name!", message.getMessage(null));
    }
}