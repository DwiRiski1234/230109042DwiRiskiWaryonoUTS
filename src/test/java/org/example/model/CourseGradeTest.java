package org.example.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseGradeTest {

    @Test
    void testDefaultConstructor() {
        CourseGrade courseGrade = new CourseGrade();
        assertNull(courseGrade.getCourseCode());
        assertEquals(0, courseGrade.getCredits());
        assertEquals(0.0, courseGrade.getGradePoint());
    }

    @Test
    void testParameterizedConstructor() {
        CourseGrade courseGrade = new CourseGrade("IF101", 3, 4.0);

        assertEquals("IF101", courseGrade.getCourseCode());
        assertEquals(3, courseGrade.getCredits());
        assertEquals(4.0, courseGrade.getGradePoint());
    }

    @Test
    void testSettersAndGetters() {
        CourseGrade courseGrade = new CourseGrade();

        courseGrade.setCourseCode("IF202");
        courseGrade.setCredits(4);
        courseGrade.setGradePoint(3.5);

        assertEquals("IF202", courseGrade.getCourseCode());
        assertEquals(4, courseGrade.getCredits());
        assertEquals(3.5, courseGrade.getGradePoint());
    }
}
