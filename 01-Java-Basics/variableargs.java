import java.util.Arrays;

public class variableargs {
    public static void main(String[] args) {
        varargs(2,23,233,3,4,342,3423,32);
    }

    private static void varargs(int...v) {
        System.out.println(Arrays.toString(v));

    }
}
