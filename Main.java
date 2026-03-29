package Student_Management_System;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        
        List<Student> students = new ArrayList<>();
        Map<String, Integer> scoreOfStudent = new HashMap<>();
        //Set<Integer> scores = new HashSet<>();

        GraduateStudent gs1 = new GraduateStudent("Shikamaru Nara", 24, 'A', "Design and Implementation of a Student Management System Using Java and Spring Boot");
        GraduateStudent gs2 = new GraduateStudent("Megumi Fushiguro", 23, 'B', "Recommendation System for E-commerce using Machine Learning");
        UndergraduateStudent ugs1 = new UndergraduateStudent("Monkey D. Luffy", 19, 'F', "Software Engineer");
        UndergraduateStudent ugs2 = new UndergraduateStudent("Tanjiro Kamado", 20, 'D', "Data Science");
        UndergraduateStudent ugs3 = new UndergraduateStudent("Light Yagami", 21, 'A', "Data Analysis");

        students.add(gs1);
        students.add(gs2);
        students.add(ugs1);
        students.add(ugs2);
        students.add(ugs3);

        scoreOfStudent.put(gs1.getName(), 97);
        scoreOfStudent.put(gs2.getName(), 85);
        scoreOfStudent.put(ugs1.getName(), 20);
        scoreOfStudent.put(ugs2.getName(), 67);
        scoreOfStudent.put(ugs3.getName(), 97);

        /*for (Student student : students) {

            student.introduce();

            if (student instanceof Assessable) {

                ((Assessable) student).assess();

            }

        }*/

        System.out.println("\nAll of the students information:");

        students.forEach(Student::introduce);

        System.out.println("\nName of students: ");
        
        students.stream()
        .map(Student::getName)
        .forEach(System.out::println);
        
        System.out.println("\nStudent by the alphabetically orders: ");
        
        students.stream()
                .sorted((s1, s2) -> s1.getName().compareTo(s2.getName()))
                .forEach(Student::introduce);
        
        System.out.println("\nGraduated Students:");

        students.stream()
                .filter(s -> s instanceof GraduateStudent)
                .forEach(Student::introduce);

        List<Student> undergrads = students.stream()
                                    .filter(s -> s instanceof UndergraduateStudent)
                                    .collect(Collectors.toList());

        System.out.println("\nUndergraduate Student: ");

        undergrads.forEach(Student::introduce);

        scoreOfStudent.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(entry -> System.out.println('\n' + entry.getKey() + " is the top student with " + entry.getValue() + " score!"));
                
        System.out.println("\nScores:");
        scoreOfStudent.values()
                    .stream()
                    .collect(Collectors.toSet())
                    .forEach(System.out::println);


        /*scoreOfStudent.values()
                    .stream()
                    .forEach(scoore -> scores.add(scoore));

        System.out.println("\nScore: ");

        for (Integer score : scores) {

            System.out.println(score);

        }*/

    }
    
}
