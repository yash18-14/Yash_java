abstract class Telephone{
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
}
class Smartphone extends Telephone{
    @Override
    void ring(){
        System.out.println("The phone is ringing...");
    }
    @Override
    void lift(){
        System.out.println("Please lift the phone!");
    }
    @Override
    void disconnect(){
        System.out.println("The phone is now disconnect to the user!");
    }
    void def(){
        System.out.println("I am the method of Smart phone...");
    }
}
public class Poly{
    public static void main(String[] args){
        Telephone t = new Smartphone();
        // Smartphone t = new Smartphone();
        t.ring();
        t.lift();
        t.disconnect();
        // t.def(); --> It is not valid.
        Smartphone s = new Smartphone();
        s.def();
    }
}