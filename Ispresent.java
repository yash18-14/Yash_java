import java.util.Scanner;
public class Ispresent{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int user = sc.nextInt();
        int [] arr = {24,56,89,55,22};
        boolean IsPresent = false;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == user){
                IsPresent = true;
                break;
            }
        }
        if(IsPresent){
            System.out.println("Yes given integer is present in an arrar!");
        }
        else{
            System.out.println("Given integer is not present in an arrar!");
        }

    }
}