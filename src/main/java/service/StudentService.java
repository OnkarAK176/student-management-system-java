package service;

import Model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public Student getStudentById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public boolean updateStudent(int id, String name, int age, String course) {
        Student student = getStudentById(id);
        if (student == null) {
            return false;
        }
        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        return true;
    }

    public boolean deleteStudent(int id) {
        return students.removeIf(s -> s.getId() == id);
    }
}
