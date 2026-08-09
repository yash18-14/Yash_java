import java.util.Random;
import java.util.Scanner;
class GameEngine{
    int NoOfGuesses=0;
    int user;
    int number;
    GameEngine(){
        Random r = new Random();
        number = r.nextInt(100)+1;
    } 
    public void play(){
        Scanner sc = new Scanner(System.in);
   
    
        while(true){
            System.out.println("enter your guess: ");
            user = sc.nextInt();
            NoOfGuesses++;
            if(user < number){
                System.out.println("Guessed number is low");
            }
            else if(user > number){
                System.out.println("Guessed number is high");
            }
            else{
                System.out.println("Correct!");
                System.out.println("Attempts: "+NoOfGuesses);
                break;
            }
        }

    }
}
public class Game{
    public static void main(String[] args){
        GameEngine g = new GameEngine();
        g.play();
    }
}