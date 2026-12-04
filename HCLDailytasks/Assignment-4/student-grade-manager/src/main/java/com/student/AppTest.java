
package com.student;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    App app = new App();

    @Test
    void shouldCalculateAverageCorrectly() {

        double result = app.calculateAverage(151, 2);

        assertEquals(75.5, result, 0.001);
    }

    @Test
    void shouldReturnCorrectGrade() {

        assertEquals("B", app.getGrade(75.5));
        assertEquals("A", app.getGrade(95));
        assertEquals("F", app.getGrade(40));
    }
}
