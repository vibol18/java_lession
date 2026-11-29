package Encapsulation;
class Employee {
        private  int id;
        private  String name;
        private String gender;
        private int age;
    
    public Employee(int id, String name, String gender, int age){
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
    }
    void  display (){
        System.out.println("id" +id);
        System.out.print("name"+name);
        System.out.println("gender" + gender);
        System.out.println("Age"+age);
    }
}
public class Object {
    
    public static void main(String[] args) {
        Employee[] emp = new  Employee[3];
        
    }
}
