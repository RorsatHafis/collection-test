package Student_Management_System;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudentManager {

    private List<Student> students = new ArrayList<>();
    private Map<String, Integer> scoresOfStudent = new HashMap<>();

    public void addStudent(Student student) {

        if ( student == null || student.getName() == null || student.getName().isEmpty() ) {

            throw new IllegalArgumentException("Student name cannot be null or empty.");

        }

        students.add(student);
        System.out.println("Student " + student.getName() + " added successfully.");

    }

    public void addScore(String studentName, int score) {

        if (studentName == null || studentName.isEmpty()) {

            throw new IllegalArgumentException("Student name cannot be null or empty.");

        }

        if (score < 0 || score > 100) {

            throw new InvalidScoreException("Score must be between 0 and 100.");

        }

        scoresOfStudent.put(studentName, score);

    }

    public Student getStudentByIndex (int index) {

        if (index < 0 || index >= students.size()) {

            throw new IndexOutOfBoundsException("Index is out of bounds.");

        }

        System.out.println("Student at index " + index + " is " + students.get(index).getName() + ".");
        return  students.get(index);

    }

    public List<Student> getStudents() {

        return students;

    }

    public Map<String, Integer> getScoresOfStudent() {

        return scoresOfStudent;

    }   
    
}
