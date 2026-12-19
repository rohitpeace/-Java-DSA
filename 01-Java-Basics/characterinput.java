import java.util.*;
public class characterinput {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        // System.out.println(ch);
        int n= input.nextInt();
        char[] ch= new char[n];
        for(int i=0;i<n;i++){
             ch[i]= input.next().charAt(0);
        }
       
        System.out.println(Arrays.toString(ch));
        
}
}