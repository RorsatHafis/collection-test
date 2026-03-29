package Student_Management_System;

public class UndergraduateStudent extends Student implements Assessable{

    private String major;

    public UndergraduateStudent (String name, int age, char grade, String major) {

        super(name, age, grade);
        this.major = major;

    }

    @Override
    public void assess() {

        System.out.println(getName() + " is taking an exam.");

    }

    @Override
    public void introduce () {

        System.out.println("Name: " + getName() + ", Age: " + getAge() + ", Major: " + major + ", Grade: " + getGrade());

    }
    
}
