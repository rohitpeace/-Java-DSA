import java.util.Scanner;

public class Linearsearc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean found = false;
        int targtet=sc.nextInt();
        int[] nums={1,2,4,5,6};
        for (int i = 0; i < nums.length; i++) {
            if(nums[i]==targtet){
               System.out.println(i);
               found=true;
            }
        }
        if(!found){
            System.out.println("element not found");
        }
        sc.close();

    }
}
