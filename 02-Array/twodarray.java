import java.util.Arrays;
import java.util.Scanner;

public class twodarray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[][] nums= new int[3][3];
        for (int row = 0; row < nums.length; row++) {
            for (int col = 0; col < nums.length; col++) {
                     nums[row][col]=sc.nextInt();
            }
        }
        for (int[] arr:nums) {
            System.out.println(Arrays.toString(arr));
        }
        sc.close();
    }
}
