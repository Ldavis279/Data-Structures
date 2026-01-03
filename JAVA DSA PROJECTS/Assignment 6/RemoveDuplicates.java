// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    6
// IDE Name:      Intellij

import java.util.Scanner;

public class RemoveDuplicates {

   //this method splits the string input into an array, then removes
   // duplicates when  entering into a BST by using the search method
   // in the if statement before insert, then returns the BST;
    public static BST removeDuplicates(String s){
        String[] wordArray = s.split("\\s+");   // splits string into words between each space
        BST <String> StringTree = new BST <>();       //creates BST to store non duplicated values
        for(String word: wordArray ){                 //foreach loop to check and insert words into BST
            if(!StringTree.search(word)){             //if statement to check if words is already in BST
                StringTree.insert(word);              //if not then inserts into BST
            }
        }
      return StringTree;                              //returns BST

    }



public static void main(String[] args){

//menu scanner
Scanner scan = new Scanner(System.in);
//data input scanner
Scanner dataInputScan = new Scanner(System.in);

String inputHolder="";
//array to hold input

//menu choice type
int choice =0;

//moves menu down one line
System.out.println();

// do-while loop to repopulate menu until user enters 3
do {
//try catch to handle any errors if user puts letters or doubles instead of integers
try {
    //menu to show to user what options is available
    System.out.println("----------------MAIN MENU---------------");
    System.out.println("1. Read input string");
    System.out.println("2. Remove duplicates and display outputs");
    System.out.println("3. Exit program");
    System.out.println();
    System.out.print("Enter option number:  ");
    choice = scan.nextInt(); // gets users choice
    scan.nextLine();

//Ask user for string and Read input String
    if (choice == 1) {
        System.out.println();
        System.out.println();
        System.out.print("Enter Text: ");
        inputHolder = scan.nextLine();  // gets users string
        System.out.println();
        System.out.println();
    }


//create a for loop for the array size entering it into a BST and search each
    else if (choice == 2) {
        // if string is empty, print invalid option since you cant remove duplicates from nothing
        if(inputHolder.isEmpty()){
            System.out.println();
            System.out.println();
            System.out.println("Invalid Option, Enter a String Input to continue");
            System.out.println();
            System.out.println();
        }
        //else print original string then call removeDuplicates method to turn array into BST with no duplicates
        else {
            System.out.println();
            System.out.println();
            System.out.println("Original Text:");
            System.out.println(inputHolder);
            System.out.println();
            System.out.println("Processed Text:");
            removeDuplicates(inputHolder).inorder(); //prints BST inorder
            System.out.println();
            System.out.println();
        }

    }


    //if user chooses 3, prints exiting... and quits program
    else if (choice == 3){
        System.out.println();
        System.out.println();
        System.out.println("Exiting...");
        System.out.println();
    }

// else the choice entered is not 1-3 which is invalid
    else{
        System.out.println("\n\nInvalid Option Choice.\n\n");
    }


}
catch(Exception e) {
    System.out.println("\n\nInvalid Option Choice. \n\n");
    scan.nextLine();
} // catches invalid input adn prints invalid input option
}while(choice != 3); // quits when choice is 3
}
}

