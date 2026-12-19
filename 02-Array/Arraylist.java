import java.util.*;
public class Arraylist {
    public static void main(String[] args) {
         Scanner sc= new Scanner(System.in);
        ArrayList<Integer> list= new ArrayList<>(5);
        for(int i=0;i<5;i++){
            list.add(sc.nextInt());
        }
        for(int i : list){
            System.out.println(i);
        }
        sc.close();
    }
}
