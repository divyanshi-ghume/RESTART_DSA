package Array.Day_2;

public class LargerNoArr {
    public static void main(String[] Args){

        int[] Arr = {12, 45, 7, 89, 23};
        int larger = 0;
        for(int i = 0 ; i<Arr.length; i++){
           if(Arr[i]>larger){
            larger = Arr[i];
           }
        }
        System.out.println("Larger element is:" +larger);
    }
}
