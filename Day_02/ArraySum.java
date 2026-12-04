package Array.Day_2;

public class ArraySum {
    public static void main(String[] Args){

        int[] Arr = {10, 20, 30, 40};
        int sum =0;
        for(int i= 0; i<Arr.length;i++){
           sum = sum + Arr[i];
        }

        System.out.println("Sum of array elements are:" +sum);
    }

}
