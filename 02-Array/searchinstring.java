import java.util.Scanner;

public class searchinstring {
    public static void main(String[] args) {
        String name="codebase";
        Scanner sc= new Scanner(System.in);
        char target=sc.next().charAt(0);
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)==target){
                System.out.println(i+"targetr found");
            }
        }
    }
}
