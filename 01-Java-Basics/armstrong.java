// import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        //  Scanner sc= new Scanner(System.in);
        // int n =sc.nextInt();
    //    System.out.println(isarmstrong(i));
       for(int i=100;i<=999;i++){
        if(isarmstrong(i)){
            System.out.println(i);
        }
       }
    }
    
    private static boolean isarmstrong(int k){
        int sum=0;
        int original=k;
        ;
        while(k>0){
            int last= k%10;
            sum=sum+ last*last*last;
            k=k/10;
            
        }
        if(sum==original){
            return true;
        }
        return false;

    }


}
