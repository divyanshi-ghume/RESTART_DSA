package Array.Day_3.String;

public class Reverse {
    public static void main(String[] Args){
        String str = "Neha";
        int i = str.length();

        for(i = str.length(); i>0;i--){
        System.out.println(str.charAt(i-1));
        }
    }
}
