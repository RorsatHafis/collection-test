package Student_Management_System;

public class Student {

    private String name;
    private int age;
    private char grade;

    public Student (String name, int age, char grade) {

        this.name = name;
        this.age = age;
        this.grade = grade;

    }

    public String getName () {

        return name;

    }

    public int getAge () {

        return age;

    }

    public char getGrade () {

        return grade;

    }

    public void introduce () {

        System.out.println("|| Name: " + name + " || Age: " + age + " || Grade: " + grade + " ||"); 
    }

    
    
}
