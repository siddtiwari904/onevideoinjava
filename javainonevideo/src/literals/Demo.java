package literals;


import javax.swing.text.html.parser.TagElement;

public class Demo {
    public static void main(String[] args) {
        Student s1 = new Student("Siddhant",28,34,"KCC");
        System.out.println(s1.name);
    }
}
class Student{
    String name;
    int rollNo;
    int age;
    String collegeName;



    Student(String name, int rollNo, int age, String collegeName){
        this.name = name;
        this.rollNo= rollNo;
        this.age = age;
        this.collegeName = collegeName;


    }
}
