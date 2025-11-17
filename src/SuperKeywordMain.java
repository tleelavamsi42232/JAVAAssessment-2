class A{
    A(){
        System.out.println("Parent Constructor A");
    }
    void show(){
        System.out.println("show in Parent class A");
    }
}
class B extends A{
    B(){
        super();
        System.out.println("Child Constructor B");
    }
    void show(){
        super.show();
        System.out.println("show in Child class B");
    }
}

public class SuperKeywordMain {
    public static void main(){
        A a = new B();
        a.show();
    }
}
