interface SmartTvremote{
    void Start();
}
interface Tvremote extends SmartTvremote{
    void Stop();
}
class Tv implements Tvremote{
    @Override
    public void Start(){
        System.out.println("Please On this Tv.");
    }
    @Override
    public void Stop(){
        System.out.println("Please off this Tv.");
    }
    

}
public class InheritMultipleInterf{
    public static void main(String[] args){
        Tv t = new Tv();
        t.Start();
        t.Stop();

    }
}