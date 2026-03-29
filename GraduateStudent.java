package Student_Management_System;

public class GraduateStudent extends Student implements Assessable{

    private String thesisTopic;

    public GraduateStudent (String name, int age, char grade, String thesisTopic) {

        super(name, age, grade);
        this.thesisTopic = thesisTopic;

    }

    @Override
    public void assess() {

        System.out.println(getName() + " is defending their thesis.");

    }

    @Override
    public void introduce () {

        System.out.println("Name: " + getName() + ", Age: " + getAge() + ", Thesis: " + thesisTopic + ", Grade: " + getGrade());

    }
    
}
