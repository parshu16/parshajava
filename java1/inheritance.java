//this and super class topic
class Student{
    int rollno;
    public Student(int rollno){
        this.rollno=rollno;
    }
    public int getRollno(){
        return rollno;
    }
}
public class inheritance {
    public static void main(String[] args) {
        Student s1=new Student(21);
        System.out.println(s1.getRollno());
        
    }
    
}
