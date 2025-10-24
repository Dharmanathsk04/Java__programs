package kjcoding25.TasksorProblems.challenges;

import java.util.Scanner;

public class fibonacci_series {
    
    public static void main(String[] args) {
        

        Scanner input = new Scanner(System.in);

        System.out.println("enter your number : ");

        int num = input.nextInt();

        System.out.println("Here is fibonacci series");
        printfibonacci(num);


    }

    public static void printfibonacci(int num){

        if(num < 0) return;

        System.out.println("0 ");
        if(num==0) return;
        System.out.println("1 ");

        int frist = 0, second = 1;

        while(frist+second <=num){

            int third = frist+second;
            System.out.println(third+"  ");
            frist = second;
            second = third;
        }

    }
}
