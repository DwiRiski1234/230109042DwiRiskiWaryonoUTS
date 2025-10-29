package org.example.service;

import org.example.exception.CourseFullException;
import org.example.exception.StudentNotFoundException;
import org.example.model.Course;
import org.example.model.Enrollment;
import org.example.repository.CourseRepository;
import org.example.repository.StudentRepository;
import org.example.service.stub.StudentRepoStub;
import org.example.service.stub.NotificationStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentServiceStubTest {

    private EnrollmentService service;

    static class CourseRepoStub implements CourseRepository {
        @Override
        public Course findByCourseCode(String code) {
            if ("CS101".equals(code)) {
                return new Course("CS101", "Intro", 3, 30, 10, "Lect");
            }
            if ("FULL".equals(code)) {
                return new Course("FULL", "FullCourse", 3, 10, 10, "Lect");
            }
            return null;
        }

        @Override
        public boolean isPrerequisiteMet(String studentId, String courseCode) {
            return true;
        }

        @Override
        public void update(Course course) {
            // stub tidak perlu melakukan apa apa
        }
    }

    @BeforeEach
    void setUp() {
        StudentRepository studentRepo = new StudentRepoStub();
        CourseRepository courseRepo = new CourseRepoStub();
        NotificationStub notifStub = new NotificationStub();

        // PERBAIKAN: Mengganti lambda dengan kelas anonim.
        // Asumsi: Metode yang dipanggil untuk mendapatkan nilai IPK adalah calculateGPA.
        GradeCalculator gradeCalcStub = new GradeCalculator() {
            @Override
            public double calculateGPA(java.util.List<org.example.model.CourseGrade> grades) {
                return 3.5; // Stub mengembalikan nilai tetap 3.5
            }
        };

        service = new EnrollmentService(studentRepo, courseRepo, notifStub, gradeCalcStub);

        // Tambah student ke dalam stub
        ((StudentRepoStub) studentRepo).save(
                new org.example.model.Student(
                        "S001", "Stu One", "mail@test",
                        "CS", 3, 3.0, "ACTIVE"
                )
        );
    }

    @Test
    void testEnrollCourse_Success_WithStub() {
        Enrollment e = service.enrollCourse("S001", "CS101");
        assertNotNull(e);
        assertEquals("S001", e.getStudentId());
        assertEquals("CS101", e.getCourseCode());
        assertEquals("APPROVED", e.getStatus());
    }

    @Test
    void testEnrollCourse_StudentNotFound_WithStub() {
        assertThrows(StudentNotFoundException.class,
                () -> service.enrollCourse("UNKNOWN", "CS101"));
    }

    @Test
    void testEnrollCourse_CourseFull_WithStub() {
        assertThrows(CourseFullException.class,
                () -> service.enrollCourse("S001", "FULL"));
    }
}