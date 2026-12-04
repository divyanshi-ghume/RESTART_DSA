package Array.Day_2;

public class Count {
    public static void main(String[] Args){

    int[] Arr = {1, 2, 3, 4, 5, 6, 100, 7, 8};  


System.out.println(Arr.length);

    int countEven = 0;
    int countOdd =0;

    for(int i=0;i<Arr.length;i++){
     if(Arr[i] % 2 ==0 ){
        countEven++;
     }else{
        countOdd++;
     }
    }

    System.out.println("Count of Even no. in this array is:" +countEven);
    System.out.println("Count of Odd no. in this array is:" +countOdd);
    }
}
