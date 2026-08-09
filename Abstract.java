abstract class Pen{
    abstract void write();
    abstract void refill();
}
class FountainPen extends Pen{
    @Override
    void write(){
        System.out.println("Now, the pen is start writing...");
    }
    @Override
    void refill(){
        System.out.println("Now, the pen is refilling the refill...");
    }
    void changeNib(){
        System.out.println("Change nib as fountain pen.");
    }
}



public class Abstract{
    public static void main(String[] args){
        FountainPen p = new FountainPen();
        p.write();
        p.refill();
        p.changeNib();

    }
}