import java.util.Scanner;
class Palindrome {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter any Word : ");
        String word = sc.nextLine();

        System.out.println("Is Palindrome : " + isPalindrome(word));
    }

    public static boolean isPalindrome(String s) {
        String rev = "";
        for(int i=s.length()-1;i>=0;i--){
            rev= rev+s.charAt(i);
        }
        return rev.equals(s);
    }
}