// Conversion to kilometers to miles
import java.util.Scanner;
public class Ex_pr03{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter kilometers");
        float kilometers = sc.nextFloat();
        float miles = kilometers*0.6213712f;
        System.out.println(miles +" miles");

    } 
}       