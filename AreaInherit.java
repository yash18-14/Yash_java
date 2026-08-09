class Circle{
    double height;
    int radius;
    public void setRadius(int r){
        radius = r;
    }
    public double getradius(){
        return radius;
    }
    public double Circlearea(){
        return Math.PI * radius * radius;
    }


}
class Cylinder extends Circle{
    
    public double getHeight(){
        return height;
    }
   
    public void setHeight(double h){
        height = h;
    }

    public double Surface(){
        return 2 * 3.14 * radius * height;
    }

}
public class AreaInherit{
    public static void main(String[] args){
        Cylinder c = new Cylinder();
        c.setHeight(30);
        c.setRadius(5);

        System.out.println(c.Surface());
        System.out.println(c.Circlearea());


    }
}