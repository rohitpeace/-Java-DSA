import java.util.Scanner;

public class switchstat {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        String colors = sc.next();
        switch(colors){
            case "red" :
                System.out.println("red sun");
                break;
                 case "blue" :
                System.out.println("sky");
                break;
                 case "yellow" :
                System.out.println("mango");
                break;
                 case "black" :
                System.out.println("black hole");
                break;
                 default :
                System.out.println("nothing");  
        }
    }
}
