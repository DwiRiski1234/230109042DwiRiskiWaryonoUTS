package org.example.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testDefaultConstructor() {
        Course course = new Course();
        assertNotNull(course.getPrerequisites());
        assertEquals(0, course.getPrerequisites().size());
    }

    @Test
    void testParameterizedConstructor() {
        Course course = new Course("IF101", "Pemrograman", 3, 40, 20, "Pak Budi");

        assertEquals("IF101", course.getCourseCode());
        assertEquals("Pemrograman", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(20, course.getEnrolledCount());
        assertEquals("Pak Budi", course.getLecturer());
        assertNotNull(course.getPrerequisites());
        assertEquals(0, course.getPrerequisites().size());
    }

    @Test
    void testSettersAndGetters() {
        Course course = new Course();

        course.setCourseCode("IF202");
        course.setCourseName("Basis Data");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(10);
        course.setLecturer("Bu Ani");

        assertEquals("IF202", course.getCourseCode());
        assertEquals("Basis Data", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(10, course.getEnrolledCount());
        assertEquals("Bu Ani", course.getLecturer());
    }

    @Test
    void testAddPrerequisite() {
        Course course = new Course();
        course.addPrerequisite("IF101");

        assertEquals(1, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("IF101"));
    }

    @Test
    void testSetPrerequisites() {
        Course course = new Course();
        List<String> prereqList = new ArrayList<>();
        prereqList.add("IF100");

        course.setPrerequisites(prereqList);

        assertEquals(1, course.getPrerequisites().size());
        assertEquals("IF100", course.getPrerequisites().get(0));
    }
}
