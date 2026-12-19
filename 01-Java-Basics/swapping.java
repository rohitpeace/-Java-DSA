import java.util.Arrays;
public class swapping {
    public static void main(String[] args) {
        int a=6;
        int b=3;
       System.out.println(Arrays.toString(swap(a,b)));
    }

    private static int[] swap(int a, int b) {
      int temp=b;
      b=a;
      a=temp;
      return new int[]{a,b};
    }
}
