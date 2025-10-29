package org.example.service;

import org.example.exception.*;
import org.example.model.Course;
import org.example.model.Student;
import org.example.repository.CourseRepository;
import org.example.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EnrollmentServiceTest {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    @BeforeEach
    void setUp() {
        studentRepository = mock(StudentRepository.class);
        courseRepository = mock(CourseRepository.class);
        notificationService = mock(NotificationService.class);
        gradeCalculator = mock(GradeCalculator.class);

        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository,
                notificationService, gradeCalculator
        );
    }

    // ================================
    // Test MOCK: enrollCourse()
    // ================================

    @Test
    void testEnrollCourse_Success() {
        Student student = new Student("S001", "John", "john@email.com", "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("CS101", "Intro to CS", 3, 30, 20, "Mr. X");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "CS101")).thenReturn(true);

        var enrollment = enrollmentService.enrollCourse("S001", "CS101");

        assertNotNull(enrollment.getEnrollmentId());
        assertEquals("S001", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals("APPROVED", enrollment.getStatus());
        verify(notificationService, times(1))
                .sendEmail(eq(student.getEmail()), anyString(), anyString());
    }

    @Test
    void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S999", "CS101"));
    }

    @Test
    void testEnrollCourse_SuspendedStudent() {
        Student suspended = new Student("S002", "Mike", "mail@test.com",
                "CS", 3, 2.0, "SUSPENDED");
        when(studentRepository.findById("S002")).thenReturn(suspended);

        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S002", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseNotFound() {
        Student student = new Student();
        when(studentRepository.findById("S001")).thenReturn(student);

        when(courseRepository.findByCourseCode("NONE")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "NONE"));
    }

    @Test
    void testEnrollCourse_CourseFull() {
        Student student = new Student("S001", "Anna", "anna@mail.com",
                "CS", 3, 3.0, "ACTIVE");
        Course course = new Course("CS102", "DS", 3, 20, 20, "Mr. Y");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS102")).thenReturn(course);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S001", "CS102"));
    }

    @Test
    void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student("S001", "Anna", "anna@mail.com",
                "CS", 3, 3.0, "ACTIVE");
        Course course = new Course("CS103", "Algo", 3, 40, 10, "Mr. Z");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS103")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "CS103")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S001", "CS103"));
    }

    // ================================
    // Test STUB: validateCreditLimit()
    // ================================

    @Test
    void testValidateCreditLimit_WithinLimit() {
        Student student = new Student("S001", "Test", "mail@test.com",
                "CS", 3, 3.0, "ACTIVE");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(student.getGpa())).thenReturn(24);

        assertTrue(enrollmentService.validateCreditLimit("S001", 20));
    }

    @Test
    void testValidateCreditLimit_ExceedsLimit() {
        Student student = new Student("S001", "Test", "mail@test.com",
                "CS", 3, 3.0, "ACTIVE");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(gradeCalculator.calculateMaxCredits(student.getGpa())).thenReturn(18);

        assertFalse(enrollmentService.validateCreditLimit("S001", 20));
    }

    @Test
    void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("S404")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S404", 10));
    }

    // ================================
    // Test STUB: dropCourse()
    // ================================

    @Test
    void testDropCourse_Success() {
        Student student = new Student("S001", "Bob", "bob@mail.com",
                "CS", 3, 3.0, "ACTIVE");
        Course course = new Course("CS101", "Intro", 3, 10, 5, "Mr. X");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("CS101")).thenReturn(course);

        enrollmentService.dropCourse("S001", "CS101");

        verify(courseRepository, times(1)).update(course);
        verify(notificationService, times(1))
                .sendEmail(eq(student.getEmail()), anyString(), anyString());
    }

    @Test
    void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("S999")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S999", "CS101"));
    }

    @Test
    void testDropCourse_CourseNotFound() {
        Student student = new Student();
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("NONE")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "NONE"));
    }
}
