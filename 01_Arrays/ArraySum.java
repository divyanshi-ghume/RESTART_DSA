package Array;

public class ArraySum {
    public static void main(String[] Args){

       int[] arr = {1, 4, 3, 2,-1};

        int add = 0;

        for(int i =0; i<arr.length;i++){
           add = add + arr[i] ;
        }
        System.out.println("This is the sum of array:" +add);
    }
    
}
 