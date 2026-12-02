import java.util.*;
public class palindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        String str = sc.nextLine();
        boolean isPalindrome = true;
        for(int i=0;i<=str.length()/2;i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                isPalindrome = false;
                break;
            }
        }

        if(isPalindrome){
            System.out.println("String is Palindrome: "+ str);
        }
        else{
            System.out.println("String is not Palindrome: "+ str);
        }
        

    }
}
