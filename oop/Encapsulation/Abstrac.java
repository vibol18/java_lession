package Encapsulation;
class Caculator{
    // private int a;
    // private int b;
    int sum(int a,int b){
        return a+b;
    }
    int sum(int a, int b, int c){
        return a+b+c;
    }
    double sum(double a, double b){
        return a+b;
    }
}
public class Abstrac {
    public static void main(String[] args) {
        Caculator cal = new Caculator();
        System.out.println(cal.sum(12.34, 34.23));
    }
}
