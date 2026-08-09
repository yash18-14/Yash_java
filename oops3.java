class square{
    int side;
    public void setside(int s){
        side = s;
    }
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
    

}
public class oops3{

    public static void main(String[] args){
        square s = new square();
        s.setside(5);
        System.out.println("The area is " + s.area());
        System.out.println("The perimeter is " + s.perimeter());
    }
}