package com.example;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<String> students = new ArrayList<>();

    public void addStudent(String name) {
        students.add(name);
    }

    public void removeStudent(String name) {
        students.remove(name);
    }

    public List<String> getStudents() {
        return students;
    }
}
