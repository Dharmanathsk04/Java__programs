package kjcoding25.TasksorProblems.challenges;

import java.util.Scanner;

public class Palindrom {
    
     public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("enter your number : ");
        int num = input.nextInt();
        boolean ispalendrome = ispalendrome(num);


        if(ispalendrome) {

            System.out.println("your nuber is palindrome");
        }

        else{

            System.out.println("not palindrome");
        }
    }

    public static boolean ispalendrome(int num){

        return num == Reverce(num);
    }

    public static int Reverce(int num){

        int newNum = 0;

        while(num > 0) {

            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num /=10;
        }
        return newNum;
    }
}
