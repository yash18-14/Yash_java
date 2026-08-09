import java.util.Scanner;
public class Ex1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks in Maths");
        int Math = sc.nextInt();
        System.out.println("Enter your marks in Physics");
        int Physics = sc.nextInt();
        System.out.println("Enter your marks in Chemistry");
        int Chemistry = sc.nextInt();
        System.out.println("Enter your marks in English");
        int English = sc.nextInt();
        System.out.println("Enter your marks in Hindi");
        int Hindi  = sc.nextInt();
        int total = Math + Physics + Chemistry + English + Hindi;
        float Percentage = (total/500.0f)*100;   
        System.out.println(Percentage);  
}
}