package Array.Day_2;

public class Smallar {
    public static void main(String[] Args){
      int[] Arr = {35, 12, 67, 4, 90,-1};

      int j = 1;
      int small= 0;

    for(int i= 0;i<Arr.length-1;i++){
    if(Arr[i]>Arr[j])
     small = Arr[j];
    j++;
    }
System.out.print("Smaller element is :" +small);
    }

}
