package Encapsulation;

import java.util.Scanner;

class Employee{
    Scanner sc = new Scanner(System.in);
    //datamember
    private  int id;
    private String name;
    private String gender;
    private int age;
    //constructor
    public Employee(int id, String name,int age,String gender){
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    //default constuructor
    Employee(){
        id = 0;
        name = null;
        age = 0;
        gender = null;
    }
    //fuction member method member
    //output
    void display(){
        System.out.println("Id:" + id);
        System.out.println("Name:" + name);
        System.out.println("Age" + age);
        System.out.println("Gender"+gender);
    }
    //input
    void Input(){
        System.out.println("Enter id");
        id = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Name");
        name = sc.nextLine();
        System.out.println("Enter Gender:");
        gender = sc.nextLine();
        System.out.println("Enter Age:");
        age = sc.nextInt();
        sc.nextLine();
    }
}

public class oopArrayobject {

    public static void main(String[] args) {
        Scanner input = new  Scanner(System.in);
        int size = 0;
        //class     object
        Employee [] emp = new Employee[size];
        // emp[0] = new Employee(1, "Dara", 20, "Male");
        // emp[1]= new Employee(2, "Kanha", 19, "Female");
        System.out.println("Enter Size You want to add:");
        size = input.nextInt();
        for(int j =0; j<size; j++){
            emp[j]=new  Employee();
            emp[j].Input();
        }
          for(int i =0; i<emp.length;i++){
            emp[i].display();
        }
        //
    }
}

