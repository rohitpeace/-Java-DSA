import java.util.Scanner;

public class Binarysearch {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[] arr={1,3,6,7,45,76,334};
        int target=76;
        int ans =bs(arr,target);
        System.out.println(ans);
    }

    private static int bs(int[] arr, int target) {
        int start=0;
        int end=arr.length-1;
      while(start<end){
        int mid=start+(end-start)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(arr[mid]>target){
            end=mid-1;
        }
        start=mid+1;
      }
      return -1;
    }
}
