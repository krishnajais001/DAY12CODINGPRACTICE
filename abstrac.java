abstract class Super{
    public Super(){
        System.out.println("Super Constructor");
    }

    public void meth1(){
        System.out.println("Meth1 of Super");
    }

    abstract void meth2();

}

// concrete class
class sub extends Super{
@Override
public void meth2(){
    System.out.println("Meth 2");
}
}

public class abstrac {

    public static void main(String[] args) {
        Super s1 = new sub();
       
        s1.meth1();
        
    }
}