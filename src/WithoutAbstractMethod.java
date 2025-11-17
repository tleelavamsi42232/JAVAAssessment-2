abstract class T{
    void show(){
        System.out.println("Implemented method in abstract class itself");
    }
}
class L extends T{

}
public class WithoutAbstractMethod {
    public static void main(String[] args){
        T t = new L();
        t.show();
    }
}
