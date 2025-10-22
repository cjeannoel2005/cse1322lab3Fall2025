import java.util.Scanner;

// test out the changes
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
                   theatherAttributes ticketsSale = new theatherAttributes();
                   System.out.println("how many ticekts do you want to buy ? ");
                   int ticketsBought = scan.nextInt();
                   if(ticketsBought <= 50) {
                      double newAvailabletickets= theather.availableSeats - ticketsBought;
                   }
                      else{
                          System.out.println("You have bought more tickets than available. Try again");
                          break;
                   }
                   break;
                   case 3:

                       System.out.println("Do you want sell to popcorn ");
                       break;
                       case 4:
                           //end the movie session
                           //reset the number of seats to 50
                            theatherAttributes updatedAvailableSeats = new theatherAttributes();
                            updatedAvailableSeats.availableSeats = theather.availableSeats;
                            theather.availableSeats = 50;
                            System.out.println("The new total number of availables seats has been set to :" +updatedAvailableSeats.availableSeats
                            + " seats");

                           break;

                           case 5:
                               theatherAttributes updatedAtributes = new theatherAttributes();

                               /// this is the update the confection case
                               System.out.println("What confection do you want the change the price of ?");
                               String confectionSelection = scan.next();

                               if(confectionSelection.equals("soda")) {
                            System.out.print("Enter the new price of soda: ");
                               updatedAtributes.sodaPrice = scan.nextInt();
                               System.out.println("the new price of soda is: "+ updatedAtributes.sodaPrice);
                               }

                               else if(confectionSelection.equals("popcorn")) {
                                   System.out.print("Enter the new price of popcorn: ");
                                   updatedAtributes.popcornPrice = scan.nextInt();
                                   System.out.print("the new price of popcorn is : "+ updatedAtributes.popcornPrice);
                               }
                               else if(confectionSelection.equals("candy")) {
                            System.out.print("Enter the new price of candy :");
                            updatedAtributes.candyPrice = scan.nextInt();
                               System.out.print("the new price of the candy is : "+ updatedAtributes.candyPrice);
                               }

                               else{
                                   System.out.println("Invalid selection");
                               }

                               break;
           case 6:
               // shows the current balance for the program
               System.out.println("the current balance is " +theather.currentBalance);
               break;
           case 7:
               // shows the price of a ticket and the snack
               System.out.println("the ticket price is :"+theather.ticketPrice );
               System.out.println("Snacks prices are as follows: popcorn" + theather.popcornPrice + "" +
                       "candy price: "+ theather.candyPrice + " and soda prices " + theather.sodaPrice);
               break;

                               case 8:
                                     System.out.println("this is the end of the program !!");
                                   break;
       }


        }

    }
