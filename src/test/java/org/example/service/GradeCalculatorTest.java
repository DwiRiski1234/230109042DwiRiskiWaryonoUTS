package org.example.service;

import org.example.model.CourseGrade;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Collections;
import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    // ========================================================================
    // TEST UNTUK calculateGPA
    // ========================================================================

    @Test
    void calculateGPA_shouldReturnZero_forNullOrEmptyGrades() {
        // Case 1: List null
        assertEquals(0.0, calculator.calculateGPA(null), 0.001,
                "GPA harus 0.0 untuk list null.");
        // Case 2: List kosong
        assertEquals(0.0, calculator.calculateGPA(Collections.emptyList()), 0.001,
                "GPA harus 0.0 untuk list kosong.");
    }

    @Test
    void calculateGPA_shouldReturnCorrectGPA_withMultipleCourses() {
        // (4.0 * 3 SKS) + (3.0 * 2 SKS) = 18.0 Poin / 5 SKS = 3.60
        // Menggunakan constructor yang VALID: CourseGrade(String courseCode, int credits, double gradePoint)
        List<CourseGrade> grades = List.of(
                new CourseGrade("CS101", 3, 4.0),
                new CourseGrade("MA101", 2, 3.0)
        );
        assertEquals(3.60, calculator.calculateGPA(grades), 0.001,
                "GPA harus 3.60.");
    }

    @Test
    void calculateGPA_shouldHandleRounding_toTwoDecimals() {
        // (3.0*1) + (3.0*1) + (3.0*1) + (2.9*1) = 11.9 Poin / 4 SKS = 2.975
        // Hasilnya harus dibulatkan ke 2.98
        // Menggunakan constructor yang VALID
        List<CourseGrade> gradesToRound = List.of(
                new CourseGrade("C1", 1, 3.0),
                new CourseGrade("C2", 1, 3.0),
                new CourseGrade("C3", 1, 3.0),
                new CourseGrade("C4", 1, 2.9)
        );
        assertEquals(2.98, calculator.calculateGPA(gradesToRound), 0.001,
                "GPA harus dibulatkan ke 2.98.");
    }

    @Test
    void calculateGPA_shouldReturnZero_forZeroCredits() {
        // Total SKS 0, total poin 0
        // Menggunakan constructor yang VALID
        List<CourseGrade> grades = List.of(
                new CourseGrade("C1", 0, 4.0),
                new CourseGrade("C2", 0, 3.0)
        );
        // Case 3: totalCredits == 0
        assertEquals(0.0, calculator.calculateGPA(grades), 0.001,
                "GPA harus 0.0 jika total SKS adalah 0.");
    }

    @Test
    void calculateGPA_shouldThrowException_forInvalidGradePoint() {
        // KARENA VALIDASI TIDAK ADA DI CONSTRUCTOR CourseGrade, VALIDASI HARUS ADA DI calculateGPA

        // Case 4: Grade Point < 0
        List<CourseGrade> gradesLow = List.of(
                new CourseGrade("C1", 3, -0.1) // Membuat objek, tapi calculateGPA harus melempar
        );
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGPA(gradesLow),
                "Harus melempar pengecualian untuk Grade Point < 0.");

        // Case 5: Grade Point > 4.0
        List<CourseGrade> gradesHigh = List.of(
                new CourseGrade("C1", 3, 4.1) // Membuat objek, tapi calculateGPA harus melempar
        );
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGPA(gradesHigh),
                "Harus melempar pengecualian untuk Grade Point > 4.0.");
    }

    // ========================================================================
    // TEST UNTUK determineAcademicStatus
    // ========================================================================
    // ... (metode ini tidak diubah karena tidak ada ClassCastException)

    @Test
    void determineAcademicStatus_shouldThrowException_forInvalidInput() {
        // Case 1: Invalid GPA
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(-0.1, 1));
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(4.1, 1));
        // Case 2: Invalid Semester
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(3.0, 0));
    }

    // Semester 1-2: IPK >= 2.0 → ACTIVE, IPK < 2.0 → PROBATION
    @Test
    void determineAcademicStatus_Semester1to2_shouldReturnCorrectStatus() {
        // Case 3: Semester <= 2, GPA >= 2.0
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.0, 1));
        // Case 4: Semester <= 2, GPA < 2.0
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.99, 2));
    }

    // Semester 3-4: IPK >= 2.25 → ACTIVE, IPK 2.0-2.24 → PROBATION, IPK < 2.0 → SUSPENDED
    @Test
    void determineAcademicStatus_Semester3to4_shouldReturnCorrectStatus() {
        // Case 5: Semester <= 4, GPA >= 2.25
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.25, 3));
        // Case 6: Semester <= 4, GPA 2.0-2.24
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.24, 4));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.0, 3));
        // Case 7: Semester <= 4, GPA < 2.0
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 4));
    }

    // Semester 5+: IPK >= 2.5 → ACTIVE, IPK 2.0-2.49 → PROBATION, IPK < 2.0 → SUSPENDED
    @Test
    void determineAcademicStatus_Semester5Plus_shouldReturnCorrectStatus() {
        // Case 8: Semester > 4, GPA >= 2.5
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 5));
        // Case 9: Semester > 4, GPA 2.0-2.49
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.49, 6));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.0, 7));
        // Case 10: Semester > 4, GPA < 2.0
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 8));
    }

    // ========================================================================
    // TEST UNTUK calculateMaxCredits
    // ========================================================================
    // ... (metode ini tidak diubah karena tidak ada ClassCastException)

    @Test
    void calculateMaxCredits_shouldThrowException_forInvalidGPA() {
        // Invalid GPA
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(-0.1));
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(4.1));
    }

    // IPK >= 3.0: 24 SKS
    @Test
    void calculateMaxCredits_GPA3_0_andAbove_shouldReturn24() {
        assertEquals(24, calculator.calculateMaxCredits(3.0));
    }

    // IPK 2.5-2.99: 21 SKS
    @Test
    void calculateMaxCredits_GPA2_5to2_99_shouldReturn21() {
        assertEquals(21, calculator.calculateMaxCredits(2.99));
        assertEquals(21, calculator.calculateMaxCredits(2.5));
    }

    // IPK 2.0-2.49: 18 SKS
    @Test
    void calculateMaxCredits_GPA2_0to2_49_shouldReturn18() {
        assertEquals(18, calculator.calculateMaxCredits(2.49));
        assertEquals(18, calculator.calculateMaxCredits(2.0));
    }

    // IPK < 2.0: 15 SKS
    @Test
    void calculateMaxCredits_GPABelow2_0_shouldReturn15() {
        assertEquals(15, calculator.calculateMaxCredits(1.99));
        assertEquals(15, calculator.calculateMaxCredits(0.0));
    }
}