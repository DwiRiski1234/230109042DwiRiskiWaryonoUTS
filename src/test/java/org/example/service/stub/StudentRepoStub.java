package org.example.service.stub;

import org.example.model.Course;
import org.example.model.Student;
import org.example.repository.StudentRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentRepoStub implements StudentRepository {

    private final Map<String, Student> students = new HashMap<>();

    @Override
    public Student findById(String studentId) {
        return students.get(studentId);
    }

    @Override
    public void update(Student student) {
        students.put(student.getStudentId(), student);
    }

    @Override
    public List<Course> getCompletedCourses(String studentId) {
        // PERBAIKAN: Menghapus pemanggilan student.getCompletedCourses()
        // karena tidak ada di kelas Student. Stub ini sekarang selalu
        // mengembalikan List kosong.
        // Student student = students.get(studentId);
        // if (student != null) {
        //     return student.getCompletedCourses(); // Baris ini dihilangkan
        // }
        return List.of();
    }

    public void save(Student student) {
        students.put(student.getStudentId(), student);
    }
}