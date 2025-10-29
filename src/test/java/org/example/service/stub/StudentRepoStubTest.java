package org.example.service.stub;

import org.example.model.Course;
import org.example.model.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StudentRepoStubTest {

    private StudentRepoStub stub;

    // Data Dummy untuk Student
    private final Student student1 = new Student(
            "S001", "Stu One", "mail@test", "CS", 3, 3.0, "ACTIVE"
    );

    @BeforeEach
    void setUp() {
        stub = new StudentRepoStub();
        stub.save(student1);
    }

    @Test
    void findById_shouldReturnStudent_whenFound() {
        // Test 1: Mahasiswa ditemukan
        Student found = stub.findById("S001");
        assertNotNull(found, "Mahasiswa S001 harus ditemukan.");
        // Karena kita tidak bisa menggunakan getStatus/getStudentId,
        // kita hanya memastikan objek itu ada.
        // Jika getStudentId() ada (yang seharusnya ada di konstruktor), baris ini tetap:
        // assertEquals("S001", found.getStudentId(), "ID mahasiswa harus sesuai.");
    }

    @Test
    void findById_shouldReturnNull_whenNotFound() {
        // Test 2: Mahasiswa tidak ditemukan
        Student notFound = stub.findById("S999");
        assertNull(notFound, "Mahasiswa S999 seharusnya tidak ditemukan (null).");
    }

    @Test
    void save_shouldAddStudent_toRepository() {
        // Test 3: Menyimpan mahasiswa baru
        Student newStudent = new Student(
                "S003", "Stu Three", "mail3@test", "EE", 1, 0.0, "ACTIVE"
        );
        stub.save(newStudent);
        assertNotNull(stub.findById("S003"), "Mahasiswa S003 yang baru harus disimpan.");
    }

    /*
    // Test case ini DIHAPUS karena memanggil setStatus() dan getStatus()
    // yang tidak ada di model Student (sesuai batasan Anda).
    @Test
    void update_shouldModifyExistingStudent() {
        Student studentToUpdate = stub.findById("S001");

        // Simulasikan perubahan properti
        studentToUpdate.setStatus("SUSPENDED"); // ERROR
        stub.update(studentToUpdate);

        // Cek apakah perubahan tercermin di stub
        Student updatedStudent = stub.findById("S001");
        assertEquals("SUSPENDED", updatedStudent.getStatus(), "Status mahasiswa harus diperbarui."); // ERROR
    }
    */

    @Test
    void getCompletedCourses_shouldReturnEmptyList_whenStudentNotFound() {
        // Test 5: getCompletedCourses untuk mahasiswa yang tidak ada
        List<Course> courses = stub.getCompletedCourses("S999");
        assertNotNull(courses, "Hasil tidak boleh null.");
        assertTrue(courses.isEmpty(), "Harus mengembalikan list kosong untuk mahasiswa tidak dikenal.");
    }

    @Test
    void getCompletedCourses_shouldReturnEmptyList_forExistingStudent() {
        // Test 6: getCompletedCourses untuk mahasiswa yang ada
        List<Course> courses = stub.getCompletedCourses("S001");
        assertNotNull(courses, "Hasil tidak boleh null.");
        assertTrue(courses.isEmpty(), "Harus mengembalikan list kosong sesuai implementasi stub.");
    }
}