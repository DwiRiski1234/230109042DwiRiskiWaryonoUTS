package org.example.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    // ===================
    // Test untuk Course
    // ===================
    @Test
    void testCourseSettersAndGetters() {
        Course course = new Course();

        course.setCourseCode("CS101");
        course.setCourseName("Pemrograman");
        course.setCredits(3);
        course.setCapacity(30);
        course.setEnrolledCount(25);
        course.setLecturer("Dosen A");
        course.setPrerequisites(Arrays.asList("MAT101"));

        assertEquals("CS101", course.getCourseCode());
        assertEquals("Pemrograman", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(30, course.getCapacity());
        assertEquals(25, course.getEnrolledCount());
        assertEquals("Dosen A", course.getLecturer());
        assertEquals(1, course.getPrerequisites().size());
    }

    @Test
    void testCourseConstructorAndAddPrerequisite() {
        Course course = new Course("CS102", "Struktur Data", 3, 40, 10, "Dosen B");
        course.addPrerequisite("CS101");

        assertEquals("CS102", course.getCourseCode());
        assertEquals("Struktur Data", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals("Dosen B", course.getLecturer());
        assertTrue(course.getPrerequisites().contains("CS101"));
    }

    // ======================
    // Test untuk Enrollment
    // ======================
    @Test
    void testEnrollmentSettersAndGetters() {
        Enrollment enrollment = new Enrollment();

        LocalDateTime now = LocalDateTime.now();
        enrollment.setEnrollmentId("ENR001");
        enrollment.setStudentId("ST001");
        enrollment.setCourseCode("CS101");
        enrollment.setEnrollmentDate(now);
        enrollment.setStatus("PENDING");

        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("ST001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testEnrollmentConstructor() {
        LocalDateTime date = LocalDateTime.now();
        Enrollment enrollment = new Enrollment("ENR002", "ST002", "CS102", date, "APPROVED");

        assertEquals("ENR002", enrollment.getEnrollmentId());
        assertEquals("ST002", enrollment.getStudentId());
        assertEquals("CS102", enrollment.getCourseCode());
        assertEquals(date, enrollment.getEnrollmentDate());
        assertEquals("APPROVED", enrollment.getStatus());
    }

    // ===============
    // Test untuk Student
    // ===============
    @Test
    void testStudentSettersAndGetters() {
        Student student = new Student();

        student.setStudentId("ST001");
        student.setName("Dwi Riski");
        student.setEmail("dwi@mail.com");
        student.setMajor("Informatika");
        student.setSemester(5);
        student.setGpa(3.5);
        student.setAcademicStatus("ACTIVE");

        assertEquals("ST001", student.getStudentId());
        assertEquals("Dwi Riski", student.getName());
        assertEquals("dwi@mail.com", student.getEmail());
        assertEquals("Informatika", student.getMajor());
        assertEquals(5, student.getSemester());
        assertEquals(3.5, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testStudentConstructor() {
        Student student = new Student("ST002", "Budi", "budi@mail.com",
                "Sistem Informasi", 3, 3.0, "PROBATION");

        assertEquals("ST002", student.getStudentId());
        assertEquals("Budi", student.getName());
        assertEquals("budi@mail.com", student.getEmail());
        assertEquals("Sistem Informasi", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.0, student.getGpa());
        assertEquals("PROBATION", student.getAcademicStatus());
    }
}
