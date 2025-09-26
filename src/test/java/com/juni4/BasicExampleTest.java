package com.juni4;

import org.junit.*;

//@Ignore("Ignoring the entire class for demonstration purposes")
public class BasicExampleTest {

    @BeforeClass //Executes only once before all tests
    public static void beforeClass(){
        System.out.println("Setting up the Before Class...");
    }

    @Before //Executes before each test
    public void setUp(){
        System.out.println("Setting up the test...");
    }

    @Test
    public void testExampleOne(){
        System.out.println("This is a basic example of a JUnit 4 test.");
    }

    @Ignore("Ignoring this test for demonstration purposes")
    @Test
    public void testExampleTwo(){
        System.out.println("This is another basic example of a JUnit 4 test.");
    }

    @Test(expected = Exception.class)
    public void testExampleThree() throws Exception {
        System.out.println("This is a 3rd example of a JUnit 4 test.");
        throw new Exception("This is a forced exception for testing purposes.");
    }

    @Test(timeout = 1000) //Test will fail if it takes longer than 1000 milliseconds
    public void testExampleFour() throws InterruptedException {
        System.out.println("This is a 4th example of a JUnit 4 test.");
        System.out.println("Simulating a delay...");
        Thread.sleep(500); //Sleep for 500 milliseconds
    }

    @After //Executes after each test
    public void tearDown(){
        System.out.println("Tearing down the test...");
    }

    @AfterClass //Executes only once after all tests
    public static void afterClass(){
        System.out.println("Setting up the After Class...");
    }
}
