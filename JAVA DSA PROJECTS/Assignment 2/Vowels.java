// Name:		  Logan Davis
// Class:	  CS 3305/W01
// Term:		  Fall 2025
// Instructor:   Sharon Perry
// Assignment:   2
// IDE Name:	  intellij
import java.util.Objects;
import java.util.Scanner;

class Vowels{

/*
takes in string, and checks first letter, adds 1 to vowel count if value is a vowel
 if not it skips. finally it uses recurison and makes the string one letter smaller and
repeats
*/
  public static int countVowels(String str) {
    
    //base case, this adds zero to the # of vowels and sends it back down the call stack
    if (str.length() == 0) return 0;
    
    //this saves the first letter of the string
    char firstLetter = Character.toLowerCase(str.charAt(0));
    
    //this saves the number of vowels
    int vowelCounter=0;
    
    //if theres a vowel we add it to vowel counter
    if(firstLetter == 'a' || firstLetter == 'e' || firstLetter == 'i' || firstLetter == 'o' || firstLetter == 'u')
    {
      vowelCounter+=1;
    }
    
    //returns the vowel count and runs the method again with the substring to check its first 
    // until empty
    return vowelCounter +countVowels(str.substring(1));
}


  public static void main(String[] args)
  {
 
  //holds choice for menu 
  int choice=0;
  //holds input for string
  String userInput="";
  //creates input scanner for user to enter choices or string
  Scanner scan = new Scanner(System.in);
  
  
  //redisplays menu until user enters 3
   do{
  try{
   //menu display
    System.out.println();
    System.out.println("---------MAIN MENU---------");
    System.out.println("1.  Read input string");
    System.out.println("2.  Compute number of vowels");
    System.out.println("3.  Exit program");
    System.out.println();
    System.out.print("Enter option number:  ");
   
   
   
   //takes in users choice
   choice=scan.nextInt();
   scan.nextLine();// just in case it skips



   //checks if choice is valid, if so does the command
     if(choice == 1) { 
     
      System.out.println();
      System.out.print("Enter input string:   ");
      userInput=scan.nextLine();
      System.out.println("You entered string: " + userInput);
     }
   
   
   //prints the string and the number of vowels
    else if(choice == 2){
    if(userInput.equals(""))
    {
       System.out.println();
       System.out.println("No String Entered");
       System.out.println();
       
    }
    else{
       System.out.println();
      System.out.println("You entered string: " + userInput);
      System.out.println("Number of vowels:   " + countVowels(userInput));
      }
    }
    
   else if (choice == 3) {
   System.out.println();
   System.out.println("Exiting program...");
    }
    
   //catch any wrong integers
     else {
     System.out.println();
     System.out.println("Invalid Choice");
     }
   
  }
  //catch all 
  catch(Exception e){
    System.out.println("\nInvalid Choice");
    scan.nextLine(); //clears bad input
  } 
   
   
  } while(choice != 3);
   
  // if user chooses 3, it leaves the while loop and closes program
  System.exit(0);  
  }
  
}

