package Student_Management_System;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        
        //Set<Integer> scores = new HashSet<>();

        StudentManager manager = new StudentManager();

        GraduateStudent gs1 = new GraduateStudent("Shikamaru Nara", 24, 'A', "Design and Implementation of a Student Management System Using Java and Spring Boot");
        GraduateStudent gs2 = new GraduateStudent("Megumi Fushiguro", 23, 'B', "Recommendation System for E-commerce using Machine Learning");
        GraduateStudent gs3 = new GraduateStudent("", 25, 'A', "Natural Language Processing for Sentiment Analysis in Social Media");
        UndergraduateStudent ugs1 = new UndergraduateStudent("Monkey D. Luffy", 19, 'F', "Software Engineer");
        UndergraduateStudent ugs2 = new UndergraduateStudent("Tanjiro Kamado", 20, 'D', "Data Science");
        UndergraduateStudent ugs3 = new UndergraduateStudent("Light Yagami", 21, 'A', "Data Analysis");
        
        for (Student student : List.of(gs1, gs2, gs3, ugs1, ugs2, ugs3)) {

            try {

            manager.addStudent(student);

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            }

        }
        
        
      
        /*for (Student student : students) {

            student.introduce();

            if (student instanceof Assessable) {

                ((Assessable) student).assess();

            }

        }*/

        try {

            manager.addScore(gs1.getName(), 97);
            manager.addScore(gs2.getName(), 85);
            manager.addScore(ugs1.getName(), 20);
            manager.addScore(ugs2.getName(), 67);
            manager.addScore(ugs3.getName(), 97);
            manager.addScore("Escanor", 1170);

        } catch (InvalidScoreException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("\nScore addition process completed.");

        }

        try {
            
            manager.getStudentByIndex(0);
            manager.getStudentByIndex(9);
            

        } catch (IndexOutOfBoundsException e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            System.out.println("\nStudent retrieval process completed.\n");

        }

        System.out.println("\nAll of the students information:");

        manager.getStudents().forEach(Student::introduce);

        System.out.println("\nName of students: ");
        
        manager.getStudents().stream()
                .map(Student::getName)
                .forEach(System.out::println);
         
        System.out.println("\nStudent by the alphabetically orders: ");
        
        manager.getStudents().stream()
                .sorted((s1, s2) -> s1.getName().compareTo(s2.getName()))
                .forEach(Student::introduce);
        
        System.out.println("\nGraduated Students:");

        manager.getStudents().stream()
                .filter(s -> s instanceof GraduateStudent)
                .forEach(Student::introduce);

        List<Student> undergrads = manager.getStudents().stream()
                                    .filter(s -> s instanceof UndergraduateStudent)
                                    .collect(Collectors.toList());

        System.out.println("\nUndergraduate Student: ");

        undergrads.forEach(Student::introduce);
        
        manager.getScoresOfStudent().entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .ifPresent(entry -> System.out.println('\n' + entry.getKey() + " is the top student with " + entry.getValue() + " score!"));
                
        System.out.println("\nScores:");

        manager.getScoresOfStudent().values()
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
