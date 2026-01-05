class A{
    public void info(){
        System.out.println("parent class");
    }
}
class B extends A{
    public void info(){
        System.out.println("child class");
    }
}
public class overriding {
    public static void main(String[] args) {
        A v=new A();
        v.info();
        B c=new B();
        c.info();
    }
    
}
