package ATMSimulation;

import java.util.Scanner;

public class atm_card {
    public static void main(String[] args) {

        int current_balance=100;
        Scanner input = new Scanner(System.in);



        while (true){


            System.out.println("Enter a pin");

            int number =input.nextInt();
            if(number!=5533){
                System.out.println("Wrong password");
                continue;
            }
           while (true){
               System.out.println("\n -------Menu of Atm Card--------");
               System.out.println("1. check balance");
               System.out.println("2. Deposits money");
               System.out.println("3. Withdrawl money");
               System.out.println("4. Exit");

               System.out.println("enter your choice");
               int choice=input.nextInt();
               if(choice==4){
                   System.out.println("thanks");
                   break;
               }
               switch (choice){
                   case 1:
                       System.out.println("current balance" + current_balance);
                       break;

                   case 2:
                       System.out.println("enter your amount: ");
                       int deposit_amount=input.nextInt();
                       current_balance+=deposit_amount;
                       break;
                   case 3:
                       System.out.println("enter amount");
                       int withdraw_money=input.nextInt();
                       if(current_balance>=withdraw_money){
                           current_balance-=withdraw_money;
                           System.out.println("Remining balance "+ current_balance);
                       }else{
                           System.out.println("u dont have sufficint balance");
                       }

                       break;







               }

           }






        }
        //input.close();

    }
}
