// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    5
// IDE Name:      Intellij

import java.util.Scanner;

public class TestQueue{
public static void main(String[] args) {

//takes in inputs from user
Scanner scan = new Scanner(System.in);

//holds choice for menu
int choice = 0;

//Queue that holds Integer
Queue<Integer> myQueue = new Queue<>();

//creates a number value the user can put into queue
int number;


//do while loop to keep showing menu
    do {
        //try-catch to catch any random inputs that are not stated as choices
        try {
            //menu
            System.out.println("--------MAIN MENU--------");
            System.out.println("1 – Enqueue element");
            System.out.println("2 – Dequeue element");
            System.out.println("3 – Get front element");
            System.out.println("4 – get queue size");
            System.out.println("5 – Is Empty queue?");
            System.out.println("6 - Print queue");
            System.out.println("7 - Exit program");
            System.out.println();

            //ask user for choice
            System.out.print("Enter option number:  ");
            //get users choice
            choice = scan.nextInt();
            scan.nextLine(); //clear scanner


            //if user chooses 1, it asks user to enter value at end of Queue, then adds it to Queue
            if (choice == 1) {
                System.out.println();
                System.out.print("What number would you like to add into your Queue?   ");//ask value for last node
                number = scan.nextInt();//get value
                scan.nextLine();
                System.out.println("Adding value " + number + " into Your Queue.");
                System.out.print("Queue content before adding " + number + " is:   "); //shows queue before adding a new node
                myQueue.printQueue();
                System.out.println();
                myQueue.enqueue(number); //adds a new node to bottom/end of queue (linked list)
                System.out.print("Queue content after adding " + number + " is:   "); //shows queue after adding new node
                myQueue.printQueue();// prints queue
                System.out.println();
                System.out.println();
            }


            //if user chooses 2, it dequeues the value in the beginning of the list shows it, and deletes it
            else if (choice == 2) {
                //if Queue is empty, returns its empty
                if (myQueue.isEmpty()) {
                    System.out.println();
                    System.out.println("Queue is Empty");
                    System.out.println();
                } else {
                    System.out.println();
                    System.out.println("Popping top Number from Your Queue.");
                    System.out.print("Queue content before Dequeue of first Number is:   "); //shows Queue before dequeue-ing the first number/node
                    myQueue.printQueue();
                    System.out.println();
                    System.out.print("Dequeue-ing ");
                    System.out.print(myQueue.dequeue());//shows first node in queue and then deletes it
                    System.out.println("...");
                    System.out.print("Queue content after popping top Number is:   "); //shows Queue after dequeue-ing the first number/node
                    myQueue.printQueue();// prints Queue
                    System.out.println();
                    System.out.println();
                }
            }


            //if user chooses 3, it shows first number of Queue
            else if (choice == 3) {
                //if Queue is empty, returns its empty
                if (myQueue.isEmpty()) {
                    System.out.println();
                    System.out.println("Queue is Empty");
                    System.out.println();
                } else {
                    System.out.println();
                    System.out.print("Queue content before getting first Number is:   "); //shows Queue before showing the first number/node
                    myQueue.printQueue();
                    System.out.println();
                    System.out.print("First Number on Queue is:  ");
                    myQueue.front();// prints first number in Queue
                    System.out.print("Queue content after getting top Number is:   "); //shows Queue before showing the first number/node
                    myQueue.printQueue();
                    System.out.println();
                    System.out.println();
                }
            }


            //if user chooses 4, it shows size of Queue
            else if (choice == 4) {
                if (myQueue.isEmpty()) {
                    System.out.println();
                    System.out.println("Queue is Empty");
                    System.out.println();
                } else {
                    System.out.println();
                    System.out.println("Getting size of Your Queue.");
                    System.out.print("Queue size is:  ");
                    System.out.println(myQueue.getSize());// prints size of Queue
                    System.out.println();
                }
            }


            //if user chooses 5, it shows if Queue is empty
            else if (choice == 5) {
                System.out.println();
                //if Queue is empty it prints Queue is empty
                if (myQueue.isEmpty()) {
                    System.out.println("The Queue is Empty");
                }

                //else it says Queue is not empty
                else {
                    System.out.println("The Queue is not Empty");
                }

                System.out.println();
                System.out.println();
            }

            //if user chooses 6, it prints the Queue
            else if (choice == 6) {
                //if Queue is empty, it prints that the Queue is empty
                if (myQueue.getSize() == 0) {
                    System.out.println();
                    System.out.println("Queue is empty");
                    System.out.println();
                }
                //calls print method and prints Queue in order
                else {
                    System.out.println();
                    System.out.print("Queue content is: ");
                    myQueue.printQueue();
                    System.out.println();
                    System.out.println();
                }

            }

            //if user chooses 7, it quits the program
            else if (choice == 7) {
                System.out.println("\nExiting...");//exiting program
                System.exit(0);//exits program
            }

            //else catches any invalid integers
            else {
                System.out.println("\nInvalid Operations/Input \n");
            }


        }
//try-catch to catch any random inputs that are not stated as choices
        catch (Exception e) {
            System.out.println("\nInvalid Choice\n");
            scan.nextLine(); //clears scanner

        }


    } while (choice != 7);

}
}


