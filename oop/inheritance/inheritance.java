package inheritance;
//inheritance
//parent class
class Person{
    //Attribute
    public  String name = "kakada";
    private int age;
    //method member
    void speak(){
        System.out.println("Can speak");
    }
    void setAge(int age){
        this.age = age;
    }
    int getAge(){
        return  age;
    }
    void showInfo(){
        System.out.println("Age" + age);
    }
}
//child class
class Student extends Person{
    //addition Attribute
    private  String school = "Rupp";
    //addition method
    void Study(){
        System.out.println(super.name);
        System.out.println("The Student Study AT"+" "+ school);
    }
}
public class inheritance {
    public static void main(String[] args) {
        Student stu = new Student();
        Person p = new Person();
        stu.speak();
        stu.setAge(15);
        stu.Study();
        stu.getAge();
        stu.showInfo();
    }
}
