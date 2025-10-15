import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
 // to use the theaterattributes
        theatherAttributes theather = new theatherAttributes();

        //test for the quiz recursion
// the is assignment 1 not lab 3 for the cse 1322 lab
     //menu options
        System.out.println("[Movie theater Manager] ");
        System.out.println("1.Sell tickets");
        System.out.println("2.End movie session");
        System.out.println("3.Change ticket price");
        System.out.println("4.Sell confection");
        System.out.println("5.Change price of confection");
        System.out.println("6. View balance");
        System.out.println("7.View prices");
        System.out.println("8. Quit");
        System.out.println("Enter option");


     Scanner scan = new Scanner(System.in);

      int userChoice  = scan.nextInt(0);

       switch(userChoice) {
           case 1:
               //ask user how many tickets they want to buy
               System.out.println("how namy tickets you want buy ?");

               break;
               case 2:
                   break;
                   case 3:

                       System.out.println("Do you want sell to popcorn ");
                       break;
                       case 4:
                           // shows the current balance for the program
                           System.out.println("the current balance is " +theather.currentBalance);
                           break;

                           case 5:
                               // shows the price of a ticket and the snack
                               System.out.println("the ticket price is :"+theather.ticketPrice );
                               System.out.println("Snacks prices are as follows: popcorn" + theather.popcornPrice + "" +
                                       "candy price: "+ theather.candyPrice + " and soda prices " + theather.sodaPrice);

                               break;
                               case 6:

                                   break;
       }


        }

    }
