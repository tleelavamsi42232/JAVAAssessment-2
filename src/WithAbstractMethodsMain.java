abstract class X{
    abstract void show();
}
class Y extends X{
    void show(){
        System.out.println("show method from X abstract class has been implemented in Y");
    }
}
public class WithAbstractMethodsMain {
    public static void main(String[] args){
        X x = new Y();
        x.show();
    }
}
