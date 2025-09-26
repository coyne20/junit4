package com.junit4.testing;

import com.junit4.BasicExample;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class BasicExampleTest {

    private BasicExample example;

    @Before //Executes before each test
    public void setUp(){
        System.out.println("Setting up the test...");
        example = new BasicExample("Hello, JUnit 4!");
    }

    @Test
    public void printMessage() {
        assertEquals("Hello, JUnit 4!", example.printMessage());
    }

    @After //Executes after each test
    public void tearDown(){
        System.out.println("Tearing down the test...");
    }
}