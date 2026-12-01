package Array;
import java.util.Scanner;

public class ArrayLarger {
    public static void main(String[] args ){
 int [] arr = {24,56,23,78,90,13,24,104,103};
     
     int larger = 0;

    for(int i =0; i<arr.length; i++){
         if(arr[i]>larger){
            larger = arr[i];
         }
     
    }
    System.out.println("Larger element is :" + larger);
    }
   
}
