package com.juni4;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

@RunWith(org.junit.runners.Parameterized.class)
public class ParameterizedTest {

    private final Integer counter;

    public ParameterizedTest(Integer counter) {
        this.counter = counter;
    }

    @Parameterized.Parameters
    public static List<Integer> data() {
        return java.util.Arrays.asList(new Integer[]{1, 2, 3, 4, 5});
    }

    @Test
    public void testWithParameters() {
        System.out.println("Test executed with parameter: " + counter);
    }

}
