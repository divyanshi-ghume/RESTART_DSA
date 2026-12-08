package Array.Day_3.String;

public class Palindrome {
    public static void main(String[] Args){
        String str = "maam";
        String rev = "";

        for(int i= str.length(); i>0;i--){
        rev = rev + str.charAt(i-1);
    }
    
    if(str.equals(rev)){
 System.out.println("Palindrome");
    }else{
        System.out.println("Not Palindrome");
    }
    }
}
