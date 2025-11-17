class Something{
    public int a = 10;
    private int b = 20;
    protected int c = 30;
    int d = 40;
    void show(){
        System.out.println("In class Something method");
        System.out.println("Public is"+a);
        System.out.println("Private is"+b);
        System.out.println("Protected is"+c);
        System.out.println("Default is"+d);
    }
}
public class AccessModifiersMain {
    public static void main(String[] args){
        System.out.println("In main");
        Something s = new Something();
        System.out.println("Public is"+s.a);
        System.out.println("Protected is"+s.c);
        System.out.println("Default is"+s.d);
        s.show();
    }
}
