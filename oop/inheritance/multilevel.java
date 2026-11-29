package inheritance;

import java.util.Scanner;

class Person{
    Scanner scn = new Scanner(System.in);
    public int id;
    public String name;
    public int age;
    public String gender;
}
class Teacher extends Person{
    String subject;
    public void Input(){
        System.out.print("Enter Id");
        id = scn.nextInt();
    }
}
class Student extends Teacher{
    public double score;
}
public class multilevel {
    
}
