package Array.Day_3.String;

public class SpecChar {
    public static void main(String[] Args){

        String fruit = "banana";
        String target = "a";
        int cnt = 0;

        for(int i = 0; i<fruit.length();i++){
            if(String.valueOf(fruit.charAt(i)).equals(target)){
                cnt++;
            }
        }
        System.out.println("total char of spec no is :" + cnt);
    }
}
