package org.example.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testDefaultConstructor() {
        Student student = new Student();

        assertNull(student.getStudentId());
        assertNull(student.getName());
        assertNull(student.getEmail());
        assertNull(student.getMajor());
        assertEquals(0, student.getSemester());
        assertEquals(0.0, student.getGpa());
        assertNull(student.getAcademicStatus());
    }

    @Test
    void testParameterizedConstructor() {
        Student student = new Student("ST001", "Dwi", "dwi@example.com",
                "Informatika", 5, 3.75, "ACTIVE");

        assertEquals("ST001", student.getStudentId());
        assertEquals("Dwi", student.getName());
        assertEquals("dwi@example.com", student.getEmail());
        assertEquals("Informatika", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.75, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testSettersAndGetters() {
        Student student = new Student();

        student.setStudentId("ST100");
        student.setName("Riski");
        student.setEmail("riski@example.com");
        student.setMajor("Sistem Informasi");
        student.setSemester(3);
        student.setGpa(3.20);
        student.setAcademicStatus("PROBATION");

        assertEquals("ST100", student.getStudentId());
        assertEquals("Riski", student.getName());
        assertEquals("riski@example.com", student.getEmail());
        assertEquals("Sistem Informasi", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.20, student.getGpa());
        assertEquals("PROBATION", student.getAcademicStatus());
    }
}
