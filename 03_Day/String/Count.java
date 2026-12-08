package Array.Day_3.String;

public class Count {
    public static void main(String[]Args){
        String str = "education";
        int count = 0;
        String vowels = "aeiou";

        for(int i = 0; i<str.length();i++){
            if(vowels.contains(String.valueOf(str.charAt(i)))){
                count++;
            }
        }
    System.out.println("vowels = " + count);
    }
}
