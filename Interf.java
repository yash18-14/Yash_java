interface Animal{
    void Eat();
    void Sleep();
}
class monkey{
    void Jump(){
        System.out.println("Jumping...");
    }
    void Bite(){
        System.out.println("Biting...");
    }
}
class kuman extends monkey implements Animal{
    @Override
    public void Eat(){
        System.out.println("Monkey is now eating...");
    }
    @Override
    public void Sleep(){
        System.out.println("Monkey is now Sleeping...");
    }
}
public class Interf{
    public static void main(String[] args){
        kuman m= new kuman();
        m.Jump();
        m.Bite();
        m.Sleep();
        m.Eat();
    }
}