import java.util.Scanner;

class Student{
    private int roll_no;
    private String name;
    private int age;
    void setRoll_no(int rollNo){
        this.roll_no = rollNo;
    }
    void setName(String name){
        this.name = name;
    }
    void setAge(int age){
        this.age = age;
    }
    int getRoll_no(){
        return this.roll_no;
    }
    int getAge(){
        return this.age;
    }
    String getName(){
        return this.name;
    }
}

public class StudentEncapsulationMain {
    public static void main(String[] args){
        System.out.println("Enter roll no:");
        Scanner sc = new Scanner(System.in);
        int roll_no = sc.nextInt();
        System.out.println("Enter name:");
        String name = sc.next();
        System.out.println("Enter age:");
        int age = sc.nextInt();
        Student s = new Student();
        s.setRoll_no(roll_no);
        s.setName(name);
        s.setAge(age);
        System.out.println("Data's been setted");
        System.out.println("Getting data:");
        Sytem.out.println("Roll No:"+s.getRoll_no());
        System.out.println("Name:"+s.getName());
        System.out.println("Age:"+s.getAge());

    }
}
