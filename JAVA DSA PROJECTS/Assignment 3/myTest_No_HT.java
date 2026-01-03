// Name:	      Logan Davis
// Class:	      CS 3305/W01
// Term:		  Fall 2025
// Instructor:    S. Perry
// Assignment:    3
// IDE Name:	  Intellij

//import scanner to be able to get user choices
import java.util.Scanner;

public class myTest_No_HT
{
   public static void main (String[] args)
   {
      LinkedList_No_HT myList = new LinkedList_No_HT(); //create a list object

      //create scanner for inputs
      Scanner scan = new Scanner(System.in);

      //store choice
      int choice =0;
      int number;


      //keep printing menu until option 10
      while(choice !=10) {
         //try-catch to get any bad input value types
         try {
         //menu option
         System.out.println("---------MAIN MENU--------");
         System.out.println("1 – Add First Node");
         System.out.println("2 – Add Last Node");
         System.out.println("3 – Add At Index");
         System.out.println("4 – Remove First Node");
         System.out.println("5 – Remove Last Node");
         System.out.println("6 – Remove At Index");
         System.out.println("7 – Print List Size");
         System.out.println("8 – Print List Forward");
         System.out.println("9 – Print List In Reverse");
         System.out.println("10- Exit program");

         //get user choice
         System.out.print("Enter option number:   ");
         choice = scan.nextInt();
         scan.nextLine();

         //if choice is 1, we add a node to the front of the linked list
         if (choice == 1) {
            System.out.println();
            System.out.print("What number would you like to add as the new First Node?    ");//ask value for first node
            number = scan.nextInt();//get first node value
            scan.nextLine();
            System.out.println("Adding value "+ number +" as First Node.");
            System.out.print("List content before adding " + number + " is:   "); //show list before adding a new node
            myList.printList();
            System.out.println();
            myList.addFirstNode(number); //adds a new node to front of linked list
            System.out.print("List content after adding " + number + " is:   "); //shows list after adding new node
            myList.printList();// prints list
            System.out.println();
            System.out.println();
         }

         //if choice is 2 we add a node to end of list
         else if (choice == 2) {
            System.out.println();
            System.out.print("What number would you like to add as the new Last Node?    ");//ask for value for last node
            number = scan.nextInt();//get last node value
            scan.nextLine();
            System.out.println("Adding value "+ number +" as Last Node.");
            System.out.print("List content before adding " + number + " is:   ");//shows list before adding last node
            myList.printList();
            System.out.println();
            myList.addLastNode(number);// calls add last node which adds node at the end of the linked list
            System.out.print("List content after adding " + number + " is:   "); //shows list after adding last node
            myList.printList();// prints list
            System.out.println();
            System.out.println();
         }

         //adds node at certain chosen index when choice is 3
         else if (choice == 3) {
            //try-catch to catch any invalid input types
          try {
             //check to see if list is empty, if so says it is and goes back to menu
             if(myList.countNodes() == 0)
             {
                System.out.println();
                System.out.println("List is empty");
                System.out.println();
             }
            else {
                int index; //index to hold index choice
                System.out.println();
                System.out.print("What Index would you like to add a new Node?    "); // asks for index choice
                index = scan.nextInt(); //user enters index choice

                //check to see if the index is in between the linked list
                if (index < 0 || index >= myList.countNodes()) {
                   System.out.println("Invalid index, try again\n"); //prints invalid if index is outside of list size
                }

                //adds node to specific index
                else {
                   scan.nextLine();
                   System.out.print("What Number would you like to add to the new Node?    "); //asks for value for the new node
                   number = scan.nextInt();//user enters node value
                   scan.nextLine();


                   System.out.println("Adding value " + number + " at Index " + index);
                   System.out.print("List content before adding " + number + " is:   "); //before list is changed
                   myList.printList();
                   System.out.println();
                   myList.addAtIndex(index, number); //calls method to add node at specific index
                   System.out.print("List content after adding " + number + " is:   "); //shows change afterward
                   myList.printList(); //prints list
                   System.out.println();
                   System.out.println();
                }
             }
          }catch(Exception e){System.out.println("Invalid index, try again\n"); scan.nextLine();}
         }

         //if choice is 4, removes the first node in the list
         else if (choice == 4) {
            //check to see if list is empty, if so says it is and goes back to menu
            if(myList.countNodes() == 0)
            {
               System.out.println();
               System.out.println("List is empty");
               System.out.println();
            }
            //calls the removeFirstNode method and removes first node in the list
            else {
               System.out.println();
               System.out.print("List content before removing First Node is:  "); //prints list before first node is removed
               myList.printList();
               System.out.println();
               myList.removeFirstNode();//calls the removeFirstNode method and removes first node in the list
               System.out.print("List content after removing First Node is:  ");
               myList.printList();//prints list after removal of first node
               System.out.println();
               System.out.println();
            }
         }

         //removes the last node if choice is 5
         else if (choice == 5) {
            //check to see if list is empty, if so says it is and goes back to menu
            if(myList.countNodes() == 0)
            {
               System.out.println();
               System.out.println("List is empty");
               System.out.println();
            }
            //calls the removeLastNode method and removes last node in the list
            else {

               System.out.println();
               //before and after lists printed
               System.out.print("List content before removing Last Node is:  "); //prints list before removing
               myList.printList();
               System.out.println();
               myList.removeLastNode(); //calls the removeLastNode method and removes last node in the list
               System.out.print("List content after removing Last Node is:  ");
               myList.printList(); //prints list after removing
               System.out.println();
               System.out.println();
            }
         }

         //Removes a node at index X if choice is 6
         else if (choice == 6) {
            //try catch to catch wrong input types
            try {
               //checks to see if my list is empty
               if(myList.countNodes() == 0)
               {
                  System.out.println();
                  System.out.println("List is empty");
                  System.out.println();
               }
               //calls removeAtIndex method and removes that specific index
               else {

                  int index; //create index to hold index choice
                  System.out.println();
                  System.out.print("What Index would you like to remove the specific Node?    "); //ask index they want removed
                  index = scan.nextInt(); //gets choice
                  scan.nextLine();

                  //if index is less than zero or bigger than list, then its invalid
                  if (index < 0 || index > myList.countNodes()-1 ) {
                     System.out.println("Invalid index, try again\n");
                  }

                  //else it calls removeAtIndex method and removes that specific index
                  else {
                     //prints before and after lists
                     System.out.println("Removing value node at Index " + index);
                     System.out.print("List content before removing Node at index " + index + " is:   ");
                     myList.printList();
                     System.out.println();
                     myList.removeAtIndex(index); //removes at index x
                     System.out.print("List content before removing Node at index " + index + " is:   ");
                     myList.printList();
                     System.out.println();
                     System.out.println();

                  }
               }
           }catch(Exception e){System.out.println("Invalid Input\n"); scan.nextLine(); }
         }

         //calls count nodes method and returns the number of nodes in the list
         else if(choice == 7){

               System.out.println();
               System.out.print("List Size is: " + myList.countNodes());
               System.out.println();
               System.out.println();

         }

         //if choice is 8, it prints the list in order
         else if(choice == 8){
            //check if list is empty, if so it prints list is empty
            if(myList.countNodes() == 0)
            {
               System.out.println();
               System.out.println("List is empty");
               System.out.println();
            }
            //calls print method and prints list in order
            else{
               System.out.println();
               System.out.print("List content is: "); myList.printList();
               System.out.println();
               System.out.println();
            }
         }

         //if choice is 9, it prints linked list reversed
         else if(choice == 9){
            //check if list is empty, if so it prints list is empty
            if(myList.countNodes() == 0)
            {
               System.out.println();
               System.out.println("List is empty");
               System.out.println();
            }
            //else calls the recursive method and prints list reversed.
            else{
               System.out.println();
               System.out.print("List content Reversed is: "); myList.printInReverseRecursive(myList.ListName);
               System.out.println();
               System.out.println();
            }
         }

         //if option is 10, it quits
         else if(choice == 10){
            System.out.println("\nExiting...");//exiting program
            System.exit(0);
         }

         else {System.out.println("\nInvalid Operations/Input \n");}
      }
      catch (Exception e){
         System.out.println("\nInvalid Operations/Input \n"); scan.nextLine();
      }
      }
      System.exit(0);


   }
}