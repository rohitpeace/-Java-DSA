import java.util.*;
public class fibonacci {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       System.out.println(fibbo(n));
       for(int i=0;i<n;i++){
         System.out.print(fibbo(i)+" ");
       }
    }
    // fibbonaci number using recursion 
   public static int fibbo(int n){
        if(n<=1){
            return n;
        }else{
         return fibbo(n-1) + fibbo(n-2);
        }
    
    }
    
}
