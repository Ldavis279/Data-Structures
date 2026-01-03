// Name:		  Logan Davis
// Class:	  CS 3305/W01
// Term:		  Fall 2025
// Instructor:   Sharon Perry
// Assignment:   2
// IDE Name:	  intellij

/*
   this class takes in a list of grades, and index to iterate through list, and
   a sumOfGrades variable to keep track of current sum of grades. At the end of
   the recursion (top of callstack) it returns thr sum of grades/length to get
   the avg grade.
  */
import java.util.Scanner;
class AverageGrades {

  public static double findAverage(int[] grades, int index, int SumOfGrades) {

        //see if index is equal to length, meaning its at the end of grade list
        if (grades.length == index) {
            return (double) SumOfGrades / grades.length;
        } // returns the sums of grades / grades.length

        // add current grade in list to sum of all previous grades
        SumOfGrades += grades[index];

        // recursively calls find average by putting in same list, next index of list and current kept sumOfGrades
        return findAverage(grades, index + 1, SumOfGrades);

    }


  public static void main(String[] args) {
      //creates input scanner for user to enter choices
      Scanner scan = new Scanner(System.in);

      //creates choice variable for user to put value into
      int choice = 0;

      //holds string input of list of all grades/numbers in an array
      //String input;

      //holds size of class
      int sizeOfClass = 0;

      // will hold all numbers after input array is split by " " point
      int[] gradesList = new int[0];


      // loop to get doing menu until 3 is pressed
      do {
        try {
            //display menu
            System.out.println();
            System.out.println("--------MAIN MENU-------");
            System.out.println("1.  Read class size");
            System.out.println("2.  Read class grades");
            System.out.println("3.  Compute class average");
            System.out.println("4.  Exit program");
            System.out.println();

            //ask for choice and get choice
            System.out.print("Enter option number: ");
            choice = scan.nextInt();
            scan.nextLine();


             //if choice is 1, ask for class size and get the class size
            if (choice == 1) {

                System.out.println();
                System.out.print("Enter class size:  ");
                sizeOfClass = scan.nextInt(); //gets class size and saves to sizeOfClass
                scan.nextLine(); // clears input

                //makes sure class size is positive
                if(sizeOfClass>=1)
                {
                    System.out.println();
                    System.out.println("You entered class size:  " + sizeOfClass); //showing user class size they chose
                    System.out.println();
                }
                else
                {
                    System.out.println();
                    System.out.println("Invalid Class size, Class size is now 0"); //showing user class size is now 0 cause of invalid input
                    System.out.println();
                }

            }

            // I made it like you wanted/did
            // how to get grades into array
            else if (choice == 2) {
                //resets array if invalid input for entering grades into grade list
              try {
                  //checks to see of class size is zero, if so says its invalid
                  if (sizeOfClass == 0)//check if class size is not zero
                  {
                      System.out.println();
                      System.out.println("Invalid Choice, Class Size is invalid or 0");
                      System.out.println();


                  } else {
                      System.out.println();
                      gradesList = new int[sizeOfClass]; //makes array same size as class size

                      //asks for each number one at a time in a loop and stores in grade list
                      for (int i = 0; i < sizeOfClass; i++) {
                          System.out.print("Please Enter Grade number " + (i + 1) + ":  ");
                          gradesList[i] = scan.nextInt();
                          //checks if value is between 1-100 if not it throws an error and resets array
                          if (gradesList[i] < 0 || gradesList[i] > 100) {
                              throw new Exception("Invalid grade"); // trigger catch block
                          }

                      }
                      System.out.println();
                      System.out.print("You entered grades:  "); // shows user numbers entered
                      for (int i = 0; i < sizeOfClass; i++) {
                          System.out.print(gradesList[i] + " ");

                      }
                      System.out.println();
                  }
              }
              //catches invalid input for grade list and gives error message resets grade list array
              catch (Exception e) {
                  scan.nextLine(); //clears input
                  System.out.println();
                  System.out.println("invalid choice for Grade, Grade List reset to empty");
                  gradesList = new int[0];
              }
            }


            //call findAverage method to get avg
            else if (choice == 3) {
                //if grade list or size of class is empty, it returns an error
             if(gradesList.length == 0 || sizeOfClass==0)
             {
                 System.out.println();
                 System.out.println("Class Size or Grade list is invalid or empty");
                 System.out.println();
             }
             //prints class size, grades, and Average rounded to 2 decimals
            else {
                 System.out.println();
                 System.out.println("You entered class size:  " + sizeOfClass); //showing user class size they chose
                 System.out.print("You entered grades:  ");
                 for (int i = 0; i < sizeOfClass; i++) {
                     System.out.print(gradesList[i] + " ");

                 }
                 System.out.println();
                 double roundedAverage = Math.round(findAverage(gradesList, 0, 0)*100); //Average rounded to 2 decimals
                 System.out.println("Class average:   "+roundedAverage/100);//Average rounded to 2 decimals
             }
            }

            else if (choice == 4) {
            System.out.println();
            System.out.println("Exiting program...");
            System.exit(0);
            }

            else{
                System.out.println();
                System.out.println("Invalid Choice");
                System.out.println();
            }
        }
        //catches all invalid options
        catch (Exception e) {
           scan.nextLine();//clears input
           System.out.println("Invalid Choice");
           System.out.println();
         }

      } while (choice != 4);

  }
}

/*
Other way of taking in array
//takes in the string with numbers
            System.out.println();

            //this takes in a list of grades/numbers all on one string
            System.out.println("Enter Grades (1-100)(Put space between each grade): ");
            input = scan.nextLine();

            //this splits the string where spaces are adn puts each value
            // in between the " " in the parts list
            String[] parts = input.split(" ");

            //makes the list the size of Class
            gradesList = new int[sizeOfClass];

            for (int i = 0; i < sizeOfClass; i++) {
                 gradesList[i] = Integer.parseInt(parts[i]);
                 }

            }
*/