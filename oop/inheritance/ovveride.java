//Single 
package inheritance;
class Animal{
    //datamember
    public String name = "Animal";
    
    public void Makesound(){
        System.out.println("Animal make sound");
    }
    public void setName(String name){
        this.name = name;
    }
    String getName(){
        return name;
    }
}
class Cat extends Animal{
    String name = "cat";
    @Override
    public void Makesound(){
        System.out.println(name  + "Meowwwwwwwww");
    }
}
public class ovveride {
    
    public static void main(String[] args) {
        Cat c = new Cat();
        c.setName("cat");
        c.Makesound();
    }
}
