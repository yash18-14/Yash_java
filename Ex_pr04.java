import java.util.Scanner;
public class Ex_pr04{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter you marks in subject1 ");
        int sub1 = sc.nextInt();
        System.out.println("Enter you marks in subject2 ");
        int sub2 = sc.nextInt();
        System.out.println("Enter you marks in subject3 "); 
        int sub3 = sc.nextInt();
        int total = sub1 + sub2 + sub3;
        float gtotal = (total/3.0f);
        System.out.println(gtotal);
        
        if(gtotal>=40 && sub1>=33 && sub2>=33 && sub3>=33){
            System.out.println("YOU ARE PASSED!");
        }
        else{
            System.out.println("FAIL!");
        }


    }
}