package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StudentServiceTest {

    @Test
    public void testAddStudent() {
        StudentService service = new StudentService();

        service.addStudent("Anshad");

        assertEquals(1, service.getStudents().size());
    }

    @Test
    public void testRemoveStudent() {
        StudentService service = new StudentService();

        service.addStudent("Anshad");
        service.removeStudent("Anshad");

        assertEquals(0, service.getStudents().size());
    }
}
