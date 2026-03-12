package service;

import Model.Student;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    private StudentService service;

    @BeforeEach
    void setup() {
        service = new StudentService();
        service.addStudent(new Student(1, "Onkar", 21, "CSE", "Batch A"));
    }

    @Test
    void testAddStudent() {
        service.addStudent(new Student(2, "Rahul", 22, "IT", "Batch B"));
        assertEquals(2, service.getAllStudents().size());
    }

    @Test
    void testGetStudentById() {
        Student student = service.getStudentById(1);
        assertNotNull(student);
        assertEquals("Onkar", student.getName());
        assertEquals("Batch A", student.getBatch());
    }

    @Test
    void testGetStudentByInvalidId() {
        Student student = service.getStudentById(99);
        assertNull(student);
    }

    @Test
    void testUpdateStudent() {
        boolean updated = service.updateStudent(1, "Onkar K", 22, "CSE");
        assertTrue(updated);
        assertEquals(22, service.getStudentById(1).getAge());
    }

    @Test
    void testDeleteStudent() {
        boolean deleted = service.deleteStudent(1);
        assertTrue(deleted);
        assertEquals(0, service.getAllStudents().size());
    }
}
