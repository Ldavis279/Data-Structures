// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    5
// IDE Name:      Intellij

import java.util.Scanner;
public class RadixSort{

//helper function to find max digits for values in array
public static int findMaxDigits(int[] array)
 {
        int numberOfDigits = 1; //start at one because all numbers have at least one digit
        int largest = 0; // holds largest number, 0 because all array values must be positive

        //foreach loop goes through array and compares number until largest is found
        for (int n : array)
        {
            //if largest is less than n, we set largest to equal n
            if(largest < n)
            {
                largest = n;
            }
        }

        //this counts the largest numbers amount of digits by dividing
        // by 10 to see if its above 0 or not
        while(largest >0)
        {
           largest /=10;
            if(largest > 0) numberOfDigits++;
        }

        return numberOfDigits;
    }


public static void main(){

//takes in inputs from user
Scanner scan = new Scanner(System.in);

//holds choice for menu
int choice =0;

//Queue that holds Integer
Queue <Integer> myQueue = new Queue<>();

//creates a size value user chooses for array size
int arraySize = 0;

//holds values user enters
int positiveNumber;

//creates input array to hold values
int[] inputs = new int[0];



//do while loop to keep showing menu
do {
//try-catch to catch any random inputs that are not stated as choices
    try {
        //menu
        System.out.println("---------------MAIN MENU---------------");
        System.out.println("1 – Read array size");
        System.out.println("2 – Read array values");
        System.out.println("3 – Run Radix Sort and print outputs");
        System.out.println("4 – Exit program");
        System.out.println();

        //ask user for choice
        System.out.print("Enter option number:  ");
        //get users choice
        choice = scan.nextInt();
        scan.nextLine(); //clear scanner


        //if user chooses 1, it asks user to enter array size and gets it
        if (choice == 1) {
            System.out.println();
            System.out.print("What size would you like Your Array?   ");//ask for size of the array
            arraySize = scan.nextInt();//get size
            inputs = new int[arraySize];
            System.out.println("The size of your Array is: " + arraySize);
            System.out.println();
            System.out.println();
            System.out.println();
        }


        //if user chooses 2, adds positive numbers to array if array is not empty
        else if (choice == 2) {
            try {
            //if Queue is empty, returns its empty
            if (arraySize == 0) {
                System.out.println();
                System.out.println("Array is Empty, please enter an Array Size");
                System.out.println();
            }
            else {

                    System.out.println();
                    for (int i = 0; i < arraySize; i++) {

                        System.out.print("Add a positive number to the Array: ");
                        positiveNumber = scan.nextInt();
                        scan.nextLine();

                        //checks if its negative or 0 because it wants only positive numbers
                        if (positiveNumber <= 0) {
                            System.out.println();
                            System.out.println("Invalid Option");
                            System.out.println("Array is now Empty, Array length is " + arraySize + ".");
                            System.out.println("Please go back and put all new values in the array.");
                            System.out.println();
                            System.out.println();
                            inputs = new int[arraySize];
                            break;

                        } else {
                            inputs[i] = positiveNumber;
                        }
                    }

                    if(inputs.length == 0){
                        System.out.print("Array THIS values are: ");
                        for (int values : inputs) {
                            System.out.print(values + ", ");
                        }
                        System.out.println();
                        System.out.println();
                        System.out.println();

                    }

                System.out.println();
                System.out.println();
                System.out.println();


                }
            } catch (Exception e) {
                System.out.println();
                System.out.println("Invalid Option");
                System.out.println("Array is now Empty, Array length is " + arraySize + ".");
                System.out.println();
                System.out.println();
                scan.nextLine();
            }
        }


        //if user chooses 3, it shows first number of Queue
        else if (choice == 3) {
            if (arraySize == 0 || inputs.length == 0) {
                System.out.println();
                System.out.println("Array is empty. Please enter values first.");
                System.out.println();
            }
            else {

                //prints the before sort
                System.out.println();
                System.out.print("Array values before sorting:  ");
                //does it matter that the last number has a "," ?
                for(int n : inputs)
                {
                    System.out.print( n + ", ");
                }



                //creates 10 queues to hold values 0-9 for the radix sort
                Queue[] myQueues = new Queue[10];
                for (int j = 0; j < 10; j++) {
                    myQueues[j] = new Queue<>();
                }


                // finds the max number and counts its digits to know the number
                // of times to loop to sort
                int numOfDigits = findMaxDigits(inputs);
                int numbersPlace = 1; //keeps track of digit we are sorting


                //for loop to loop x amount of times to do radix sort
                for (int pass = 0; pass < numOfDigits; pass++) {

                    //this separates all numbers into their respected queue,
                    // ex 190 would go to the 0 index queue
                    for (int n: inputs) {
                        int digit = (n / numbersPlace) % 10; //finds the value in x position/digit
                        myQueues[digit].enqueue(n); //adds the value to the respectful queue

                    }

                    // puts all the numbers back into its array
                    int index = 0; // counts position in the array
                    //for loop 10 times to get all number from each 0-9 queue
                    for (int x = 0; x < 10; x++) {
                        while (!myQueues[x].isEmpty()) {
                            inputs[index++] = (int) myQueues[x].dequeue();
                        }
                    }

                    numbersPlace *= 10; // move to next digit place (tens, hundreds…)
                }

                System.out.println();
                System.out.print("Array values before sorting:  ");
                //does it matter that the last number has a "," ?
                for(int n : inputs)
                {
                    System.out.print( n + ", ");
                }
                System.out.println();
                System.out.println();
                System.out.println();

            }
        }



    //if user chooses 4, it quits the program
    else if (choice == 4) {
        System.out.println("\nExiting...");//exiting program
        System.exit(0);//exits program
    }


    //else catches any invalid integers
    else {
        System.out.println("\nInvalid Operations/Input \n\n");
    }

}
//try-catch to catch any random inputs that are not stated as choices
catch (Exception e) {
    System.out.println("\nInvalid Choice\n\n");
    scan.nextLine(); //clears scanner

}


} while(choice != 4); //if choice is 4 it leaves loop adn ends
}
}


