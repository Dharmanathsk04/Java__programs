package kjcoding25.TasksorProblems.challenges;

import java.util.Scanner;

public class reverce {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("enter your number : ");
        int num = input.nextInt();
        int reverce = Reverce(num);
        System.out.println("Reverce number is : "+reverce);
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
