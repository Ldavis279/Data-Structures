// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    6
// IDE Name:      Intellij

import java.util.Scanner;

public class MyTestBST {
public static void main(String[] args){

//menu scanner
Scanner scan = new Scanner(System.in);
//data type scanner
Scanner dataTypeScan = new Scanner(System.in);

//menu choice type
int choice =0;

//holds element to insert into BST
    String stringElement;
    int integerElement;

//checks to see if BST is an Int or String
boolean Integertype = false;
boolean Stringtype = false;

//checks to see if BST is set, so if user try to change it they cant
boolean checkBSTtype=false;

BST<Integer> IntTree = new BST<>();
BST<String> Stringtree = new BST<>();

do {
try {
    System.out.println("----------------MAIN MENU---------------");
    System.out.println("0. Enter Tree Data Type (integer or string)");
    System.out.println("1. Insert Data Element");
    System.out.println("2. Delete Data Element");
    System.out.println("3. Search for Data Element");
    System.out.println("4. Print Tree Size");
    System.out.println("5. Path from Root to Data Element");
    System.out.println("6. Check if Empty Tree");
    System.out.println("7. Print Preorder Traversal");
    System.out.println("8. Print Inorder Traversal");
    System.out.println("9. Print Postorder Traversal");
    System.out.println("10. Exit program");
    System.out.println();
    System.out.print("Enter option number:  ");
    choice = scan.nextInt();

//asks user to enter the data type they want for their tree
    if (choice == 0) {


        if(checkBSTtype){
            System.out.println();
            System.out.println();
            System.out.print("Tree is already created, PLease use different options");
            System.out.println();
            System.out.println();

        }
        else {
            //makes checkBSTtype true so user cant switch BST type again
            checkBSTtype = true;

            //asks for data type choice via option 0 or 1
            System.out.println();
            System.out.println();
            System.out.println("What Type of Data type would you like your tree?");
            System.out.println("0. Integer");
            System.out.println("1. String");
            System.out.println();
            System.out.print("Enter option number:  ");
            int dateTypeChoice = dataTypeScan.nextInt();
            dataTypeScan.nextLine();


            //if option 0, type is true all functions to BST will be integer functions
            if (dateTypeChoice == 0) {
                System.out.println("Integer Tree Created");
                Integertype = true;
                System.out.println();
                System.out.println();
            }

            //if option 1, type is false all functions to BST will be String functions
            else if (dateTypeChoice == 1) {
                Stringtype = true;
                System.out.println("String Tree Created");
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


//inserts element data into String
    else if (choice == 1) {
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST");
            System.out.println();
            System.out.println();
        }

        //if true do integer bst stuff, asks user for element the want inserted,
        // and inserts it by calling the insert function form BST
        else if (Integertype) {
            System.out.println();
            System.out.println();
            System.out.print("Enter an Integer element into the Tree: ");
            int elementChoice = scan.nextInt();
            scan.nextLine();
            System.out.println();

            System.out.print("BST before inserting " + elementChoice +" (Inorder): ");
            IntTree.inorder();
            IntTree.insert(elementChoice);
            System.out.println();
            System.out.print("BST After inserting" + elementChoice +" (Inorder): ");
            IntTree.inorder();
            System.out.println();
            System.out.println();
            System.out.println();
        }

//else false do string bst stuff, asks user for element the want inserted,
//and inserts it by calling the insert function form BST
        else if (Stringtype) {
            System.out.print("Enter an String element into the BST: ");
            scan.nextLine();
            String element = scan.nextLine();
            System.out.println();
            System.out.print("BST before inserting " + element +" (Inorder): ");
            Stringtree.inorder();
            Stringtree.insert(element);
            System.out.println();
            System.out.print("BST After inserting " + element +" (Inorder): ");
            Stringtree.inorder();
            System.out.println();
            System.out.println();
            System.out.println();
        }

    }


    // deletes data from the element
    else if (choice == 2){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST");
            System.out.println();
            System.out.println();
        }

//if true do integer bst stuff, asks user for element the want deleted,
// and deletes it by calling the delete function form BST
        else if (Integertype) {
            System.out.println("Testing method Delete Data Element (Option 2)");
            if (IntTree.isEmpty()) {
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            } else {
                System.out.println();
                System.out.print("Enter an Integer element to delete in the BST: ");
                int elementChoice = scan.nextInt();
                scan.nextLine();
                System.out.println();
                System.out.print("BST before deleting" + elementChoice + " (Inorder): ");
                IntTree.inorder();
                IntTree.delete(elementChoice);
                System.out.println();
                System.out.print("BST after deleting" + elementChoice + " (Inorder): ");
                IntTree.inorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }

//else false do string bst stuff, asks user for element the want deleted,
// and deletes it by calling the delete function form BST
        else if (Stringtype) {
            System.out.println("Testing method Delete Data Element (Option 2)");
            if (Stringtree.isEmpty()) {
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            } else {
                System.out.print("Enter an String element to delete in the BST: ");
                scan.nextLine();
                String element = scan.nextLine();
                System.out.println();
                System.out.print("BST before deleting" + element + " (Inorder): ");
                Stringtree.inorder();
                Stringtree.delete(element);
                System.out.println();
                System.out.print("BST after deleting" + element + "(Inorder): ");
                Stringtree.inorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
    }


    // searches element in the BST adn returns true if found
    else if (choice == 3) {
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST");
            System.out.println();
            System.out.println();
        }

//if true do integer bst stuff, asks user for element they want to search,
// and searches it by calling the search function form BST
        else if (Integertype) {
            System.out.println("Testing method Search for Data Element (Option 3)");
            if (IntTree.isEmpty()) {
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            } else {
                System.out.println();
                System.out.println("Enter an Integer element to Search in the Tree");
                int elementChoice = scan.nextInt();
                scan.nextLine();
                System.out.print("Is " + elementChoice + " in the Tree: ");
                System.out.print(IntTree.search(elementChoice));
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }

//else false do string bst stuff, asks user for element they want to search,
// and searches it by calling the search function form BST
        else if (Stringtype) {
            System.out.println("Testing method Search for Data Element (Option 3)");
            if (Stringtree.isEmpty()) {
                System.out.println("The Tree is empty, please enter values into Tree");
                System.out.println();
                System.out.println();
            } else {
                scan.nextLine();
                System.out.println();
                System.out.println("Enter an String element to Search in the Tree");
                String element = scan.nextLine();
                System.out.print("Is " + element + " in the Tree: ");
                System.out.println(Stringtree.search(element));
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
    }

    //prints the BST size
    else if (choice == 4){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST to delete");
            System.out.println();
            System.out.println();
        }



//if true do integer bst stuff, Prints the current BST
        else if (Integertype) {
            System.out.println("Testing method Tree size (Option 4)");
            if(IntTree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }
            else {
                System.out.print("BST Size is: " +  IntTree.getSize());
                System.out.println();
                System.out.println();
                System.out.println();
            }
            }


//else false do string bst stuff, Prints the current BST
        else if (Stringtype) {
            System.out.println("Testing method Tree size (Option 4)");
            if(Stringtree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }
            else {
                System.out.print("BST Size is: " +  Stringtree.getSize());
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
}


    else if (choice == 5){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST to delete");
            System.out.println();
            System.out.println();
        }


        //check if the value is in the BST before
//if true do integer bst stuff, Prints the current path to an element in the BST
        else if (Integertype) {
            //check if the value is in the BST before
            if(IntTree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }

            else {
                System.out.println();
                System.out.println("Enter an Integer element to Make a path to in the BST");
                int elementChoice = scan.nextInt();
                scan.nextLine();

                //check if the value is in the BST before doing path
                if(!IntTree.search(elementChoice)){
                    System.out.println();
                    System.out.println();
                    System.out.println("element does not exist in the tree.");
                    System.out.println();
                }
                else{
                    System.out.print("\nA path from the root to Peter is: ");
                    java.util.ArrayList<BST.TreeNode<Integer>> path = IntTree.path(elementChoice);
                    for (int i = 0; path != null && i < path.size(); i++) {
                        System.out.print(path.get(i).element + " ");
                    }
                    System.out.println();
                    System.out.println();
                }
            }
        }
        //else false do string bst stuff, Prints the current path to an element in the BST
        else if (Stringtype) {
            if(Stringtree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }

            else {
                scan.nextLine();
                System.out.println();
                System.out.println();
                System.out.println("Testing method Path from Root to Data Element (Option 5)");
                System.out.println("Enter an String element to Make a path to in the BST");
                String element = scan.nextLine();

                if(!Stringtree.search(element)) {
                    System.out.println();
                    System.out.println();
                    System.out.println("element does not exist in the tree.");
                    System.out.println();
                }
                else {
                    System.out.print("\nA path from the root to " + element + " is: ");
                    java.util.ArrayList<BST.TreeNode<String>> path = Stringtree.path(element);
                    for (int i = 0; path != null && i < path.size(); i++) {
                        System.out.print(path.get(i).element + " ");
                    }
                    System.out.println();
                    System.out.println();
                }
            }
        }
    }

    //calls the is empty function to see if BST is empty
    else if (choice == 6){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST to delete");
            System.out.println();
            System.out.println();
        }


//if true do integer bst stuff, Prints the current BST
        else if (Integertype) {

            System.out.println("Testing method Check if Empty Tree (Option 6)");
            System.out.print("Is empty tree? "+IntTree.isEmpty());
            System.out.println();
            System.out.println();
            System.out.println();
        }


//else false do string bst stuff, Prints the current BST
        else if (Stringtype) {
            System.out.println("Testing method Check if Empty Tree (Option 6)");
            System.out.print("Is empty tree? "+  Stringtree.isEmpty());
            System.out.println();
            System.out.println();
            System.out.println();
        }
    }

    //this calls the preorder function and prints the BST in preorder order
    else if (choice == 7){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST to delete");
            System.out.println();
            System.out.println();
        }



//if true do integer bst stuff, Prints the current BST
        else if (Integertype) {
            System.out.println("Testing method Preorder Traversal (Option 7)");
            if(IntTree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }
            else {

                System.out.print("Preorder: ");
                IntTree.preorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }


//else false do string bst stuff, Prints the current BST
        else if (Stringtype) {
            System.out.println("Testing method Preorder Traversal (Option 7)");
            if(Stringtree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }
            else {

                System.out.print("Preorder: ");
                Stringtree.preorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
    }

    //this calls the inorder function and prints the BST in inorder order
    else if (choice == 8){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST to delete");
            System.out.println();
            System.out.println();
        }



//if true do integer bst stuff, Prints the current BST
        else if (Integertype) {
            System.out.println("Testing method Inorder Traversal (Option 8)");
            if(IntTree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }
            else {

                System.out.print("Inorder: ");
                IntTree.inorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }


//else false do string bst stuff, Prints the current BST
        else if (Stringtype) {
            System.out.println("Testing method Inorder Traversal (Option 8)");
            if(Stringtree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }
            else {

                System.out.print("Inorder: ");
                Stringtree.inorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
    }

    //this calls the postorder function and prints the BST in postorder order
    else if (choice == 9){
        // if both are false it means BST data type hasn't been chosen
        if (!Integertype && !Stringtype) {
            System.out.println();
            System.out.println("Please choose a Data Type for your BST to delete");
            System.out.println();
            System.out.println();
        }

//if true do integer bst stuff, Prints the current BST
        else if (Integertype) {
            System.out.println("Testing method Postorder Traversal (Option 9)");
            if(IntTree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }

            else{

                System.out.print("Postorder: ");
                IntTree.postorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }


//else false do string bst stuff, Prints the current BST
        else if (Stringtype) {
            System.out.println("Testing method Postorder Traversal (Option 9)");
            if(Stringtree.isEmpty()){
                System.out.println("The BST is empty, please enter values into BST");
                System.out.println();
                System.out.println();
            }

            else{

                System.out.print("Postorder: ");
                Stringtree.postorder();
                System.out.println();
                System.out.println();
                System.out.println();
            }
        }
    }

    else if (choice == 10) {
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
    scan.nextLine();
   }
}while(choice != 10);
}
}
