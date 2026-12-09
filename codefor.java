import java.util.*;
public class codefor{
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int l = sc.nextInt();
        int r = sc.nextInt();
        
        for(int i=l; i<=r; i++){
            list.add(i);
        }
        int sum = 0;
        for(int i=0; i<list.size(); i++){
            sum = sum + list.get(i);
        }
        if(list.contains(sum)){
            System.out.println(sum);
        }
        if(!list.contains(sum)){
            sum = 0;
            for(int i=0; i<list.size(); i++){
                list.remove(i);
                for(int j=0; j<list.size(); j++){
                    sum = sum+list.get(j);
                }
                if(list.contains(sum)){
                    System.out.println(sum);
                    break;
                }
            }
            
        }
    }
}