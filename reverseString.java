
import java.util.Scanner;

class reverseString{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String strReversed = new StringBuilder(str).reverse().toString();
        System.out.println(strReversed);

    }
    
}