import java.util.*;
public class q_howmanytimenumbereapp{
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
           int count=0;
        while(n>0){
         
            int last= n%10;
            if(last==k){
                count++;
            }
            n=n/10;
        }
        System.out.println(count);
    }
}