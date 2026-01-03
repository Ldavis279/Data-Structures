// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    7
// IDE Name:      Intellij


import java.util.Scanner;
public class TestPQH {
public static void main(String[] args){

//menu scanner
Scanner scan = new Scanner(System.in);
//data type scanner
Scanner dataTypeScan = new Scanner(System.in);

//menu choice type
int choice =0;

//checks to see if PQueue is an Int or String
boolean Integertype = false;
boolean Stringtype = false;

//checks to see if PQueue is set, so if user try to change it they cant
boolean checkPQ_heaptype=false;

Integer[] list1 = {99,66,44,33,22};

//Created to hold values in PQ_Heap (Either String or Integer)
PQ_heap<Integer> IntHeap = new PQ_heap<>();
PQ_heap<String> StringHeap = new PQ_heap<>();



do {
try {
    //menu
    System.out.println("----------------MAIN MENU---------------");
    System.out.println("0. Enter Queue Type (integer or string)");
    System.out.println("1. Enqueue Element");
    System.out.println("2. Dequeue Element");
    System.out.println("3. Check is_Full");
    System.out.println("4. Check is_Empty");
    System.out.println("5. Print PQueue Size");
    System.out.println("6. Display Front Element");
    System.out.println("7. Print PQueue Elements");
    System.out.println("8. Exit program");
    System.out.println();
    System.out.print("Enter option number:  ");
    choice = scan.nextInt();

//asks user to enter the data type they want for their PQ_heap
    if (choice == 0) {
        System.out.println("Testing method Choose PQueue data type (Option 0)");

//if user has already chose data type, print already chosen
        if(checkPQ_heaptype){
            System.out.println();
            System.out.println();
            System.out.print("PQ_heap is already created, PLease use different options");
            System.out.println();
            System.out.println();

        }
        else {
            //makes checkHeapType true so user cant switch Heap type again
            checkPQ_heaptype = true;

            //asks for data type choice via option 0 or 1
            System.out.println();
            System.out.println();
            System.out.println("What Type of Data type would you like your PQueue?");
            System.out.println("0. Integer");
            System.out.println("1. String");
            System.out.println();
            System.out.print("Enter option number:  ");
            int dateTypeChoice = dataTypeScan.nextInt();
            dataTypeScan.nextLine();


            //if option 0, Integer type is true, all functions to PQ_heap will be integer functions
            if (dateTypeChoice == 0) {
                System.out.println("Integer PQueue Created");
                Integertype = true;
                System.out.println();
                System.out.println();
            }

            //if option 1, String type is true all functions to PQ_heap will be String functions
            else if (dateTypeChoice == 1) {
                Stringtype = true;
                System.out.println("String PQueue Created");
                System.out.println();
                System.out.println();

            } else {
                System.out.println("Invalid Option Choice");
                dataTypeScan.nextLine();
                System.out.println();
                System.out.println();
            }
        }
    }


//inserts element data into PQueue
    else if (choice == 1) {
        System.out.println("Testing method Enqueue Element (Option 1)");
        // if both are false it means PQ_heap data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQueue");
            System.out.println();
            System.out.println();
        }

        //if true do integer PQ_heap stuff, asks user for element the user wants inserted,
        // and inserts it by calling the insert function form PQ_heap
        else if (Integertype) {
            System.out.println();
            System.out.println();
            System.out.print("Enter an Integer element into the PQueue: ");
            int elementChoice = scan.nextInt();
            scan.nextLine();
            System.out.println();

            System.out.println("Putting " + elementChoice + " into PQueue...");

            if(IntHeap.is_full()){
                System.out.println(elementChoice + " was unsuccessful because PQueue is Full");
                System.out.println();
                System.out.println();

            }
            else {
                IntHeap.enqueue(elementChoice);
                System.out.println(elementChoice + " was enqueued successful");
                System.out.println();
                System.out.println();

            }
        }

//else false do string PQueue stuff, asks user for element the want inserted,
//and inserts it by calling the insert function form PQueue
        else if (Stringtype) {
            //ask user to enter string into PQueue
            System.out.print("Enter an String element into the PQueue: ");
            scan.nextLine();
            String element = scan.nextLine();
            System.out.println();
            System.out.println("Putting " + element + " into PQueue...");

            //if PQueue is full print unsuccessful, else enqueue element and say successful
            if(StringHeap.is_full()){
                System.out.println(element + " was unsuccessful because PQueue is Full");
                System.out.println();
                System.out.println();

            }
            else {
                StringHeap.enqueue(element);
                System.out.println(element + " was enqueued successful");
                System.out.println();
                System.out.println();

            }
        }

    }


    // deletes data from the element
    else if (choice == 2) {
        System.out.println("Testing method Dequeue Element (Option 2)");
        // if both are false it means PQ_heap data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQueue");
            System.out.println();
            System.out.println();
        }



        //if true do integer PQ_heap stuff, asks user for element the user wants inserted,
        // and inserts it by calling the insert function form PQ_heap
        else if (Integertype) {
            System.out.println();
            System.out.println();
            int temp = IntHeap.dequeue();
            System.out.println("Deleting " + temp + " into PQueue...");
            System.out.println();
            System.out.println(temp + " was deleted.");
            System.out.println();
            System.out.println();


        }

//else false do string PQueue stuff, asks user for element the want inserted,
//and inserts it by calling the insert function form PQueue
        else if (Stringtype) {
            System.out.println();
            System.out.println();
            String temp = StringHeap.dequeue();
            System.out.println("Deleting " + temp + " into PQueue...");
            System.out.println();
            System.out.println(temp + " was deleted.");
            System.out.println();
            System.out.println();
        }

    }



    //Check if heap is Full
    else if (choice == 3) {
        // if both are false it means Heap data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQ_Heap");
            System.out.println();
            System.out.println();
        }

//if true do integer heap stuff, calls is empty function and returns true if empty, else false
        else if (Integertype) {
            System.out.println("Testing method isFull for PQ_Heap (Option 3)");
            if (IntHeap.is_empty()) {
                System.out.println("The PQ_Heap is empty, please enter values into PQueue");
                System.out.println();
                System.out.println();
            }
            else {
                System.out.println();
                System.out.print("PQ_heap is full? " +  IntHeap.is_full());
                System.out.println();
                System.out.println();
            }
        }

//else false do string PQueue stuff, asks user for element they want to search,
// and searches it by calling the search function form PQueue
        else if (Stringtype) {
            System.out.println("Testing method isFull for PQ_Heap (Option 3)");
            if (StringHeap.is_empty()) {
                System.out.println("The PQ_Heap is empty, please enter values into PQueue");
                System.out.println();
                System.out.println();
            }
            else {
                System.out.println();
                System.out.print("PQ_heap is full? " +  StringHeap.is_full());
                System.out.println();
                System.out.println();
            }
        }
    }


    //Check is_Empty in PQ_heap
    else if (choice == 4){
        System.out.println("Testing method PQueue is_empty (Option 4)");
        // if both are false it means Heap data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQ_Heap");
            System.out.println();
            System.out.println();
        }



//if true do integer PQueue stuff, Prints the current PQ_heap
        else if (Integertype) {
            System.out.println();
            System.out.println();
            System.out.print("PQ_heap is Empty? " +  IntHeap.is_empty());
            System.out.println();
            System.out.println();

        }


//else false do string PQ_heap stuff, Prints the PQ_heap
        else if (Stringtype) {
            System.out.println();
            System.out.println();
            System.out.print("PQ_heap is Empty? " +  StringHeap.is_empty());
            System.out.println();
            System.out.println();


        }
    }


    // print PQ_heap size
    else if (choice == 5){
        // if both are false it means PQ_Heap data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQueue");
            System.out.println();
            System.out.println();
        }

//if true do integer PQueue stuff, Prints the current path to an element in the PQueue
        else if (Integertype) {
            //check if the value is in the PQueue before
            System.out.println("Testing method Print PQueue Size (Option 5)");

            System.out.println();
            System.out.println();
            System.out.println(" PQueue size: " + IntHeap.size());
            System.out.println();
            System.out.println();

        }
        //else false do string PQueue stuff, Prints the current path to an element in the PQueue
        else if (Stringtype) {
            if(StringHeap.is_empty()){
                System.out.println("The PQueue is empty, please enter values into PQueue");
                System.out.println();
                System.out.println();
            }

            else {
                System.out.println("Testing method Print PQueue Size (Option 5)");

                System.out.println();
                System.out.println();
                System.out.println(" PQueue size: " + IntHeap.size());
                System.out.println();
                System.out.println();

            }
        }
    }

    //Display front element in heap
    else if (choice == 6){
        // if both are false it means heap data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQueue");
            System.out.println();
            System.out.println();
        }


//if true do integer PQueue stuff, Prints the current PQueue
        else if (Integertype) {
            System.out.println();
            System.out.println("Testing method Display Front Element (Option 6)");
            if(IntHeap.front() == null){
                System.out.println("The PQueue is empty, please enter values into PQueue");
            }
            else {
                System.out.print("Front element of PQueue is:  " + IntHeap.front());
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }


//else false do string Heap stuff, Prints the current PQueue
        else if (Stringtype) {
            System.out.println();
            System.out.println("Testing method Display Front Element (Option 6)");
            if(IntHeap.front() == null){
                System.out.println("The PQueue is empty, please enter values into PQueue");
            }
            else {
                System.out.print("Front element of PQueue is:  " + StringHeap.front());
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
    }

    //TODO
    //this calls the preorder function and prints the PQueue in preorder order
    else if (choice == 7){
        // if both are false it means PQueue data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your PQueue");
            System.out.println();
            System.out.println();
        }



//if true do integer PQueue stuff, Prints the current PQueue
        else if (Integertype) {
            System.out.println();
            System.out.println();
           IntHeap.PQprint();
            System.out.println();
            System.out.println();

        }


//else false do string PQueue stuff, Prints the current PQueue
        else if (Stringtype) {
            System.out.println();
            System.out.println();
            StringHeap.PQprint();
            System.out.println();
            System.out.println();
        }
    }

    //Exits the program if users picks 8
    else if (choice == 8) {
        System.out.println();
        System.out.println("Exiting...");
        System.out.println();
    }


    else{
        System.out.println("\n\nInvalid Option Choice. \n\n");
    }


}
catch(Exception e) {
    System.out.println("Invalid Option Choice. \n\n");
    System.out.println(e);
    scan.nextLine();
}
}while(choice != 8);
}



}

