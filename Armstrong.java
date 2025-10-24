package kjcoding25.TasksorProblems.challenges;

import java.util.Scanner;

public class Armstrong {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int num = input.nextInt();

        boolean isArmstrong = isArmstrong(num);

        if(isArmstrong){

            System.out.println("your number is Armstrong");
        }

        else{

            System.out.println("your number is not Armstrong ");
        }


    }

    public static boolean isArmstrong(int num){

        int finalNumber = 0;

        while(num > 0){

            int lastDigit = num % 10;
            num /=10;
            finalNumber += pow(lastDigit,noOfdigits(0));
        }
        return finalNumber == num;
    }

    public static int pow(int num1, int num2) {

        int result = 0;
        int i = 0;

        

        while(i < num2){
            result *=num1;
            i++;
        }

        return result;

    }

    public static int noOfdigits(int num) {

        int digits = 0;

        while(num > 0){

            digits++;
            num /= 10;

        }

        return digits;
    }
}
