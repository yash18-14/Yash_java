import java.util.Scanner;
public class Table{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a value of n:  ");
        int n = sc.nextInt();
        // for(int i=1; i<=10; i++){
        //     System.out.println(n*i);
        // }
        for(int i=10; i>0; i--){
            System.out.println(n*i);
        }
    }
}