abstract class Phone{
    public void Diallingtomom(){
        System.out.println("dialling to mom");

    }public void changecover(){
        System.out.println("changed the cover of my phone");
    }
    abstract void on();
    abstract void name();
}
class Smartphone extends Phone{
    public void on(){
        System.out.println("phone is on");
    }
    public void name(){
        System.out.println("rahul");
    }

}
public class Abstract {
    public static void main(String args[]){
        Phone p=new Smartphone();
        p.name();
        p.on();
        p.Diallingtomom();

    }
    
}
