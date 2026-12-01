package Array;
import java.util.Scanner;

public class ArrayScanner {
    public static void main(String[] Args){
         int [] arr = new int[5];
         System.out.println("Enter 5 numbers:");
    for(int i =0; i<arr.length;i++){
        
      Scanner in = new Scanner(System.in);
      arr[i] = in.nextInt();
    }

System.out.println("This is array no. ");
    for(int i= 0; i<arr.length;i++){
        
        System.out.print(arr[i] + " ");
    }

    }

}
