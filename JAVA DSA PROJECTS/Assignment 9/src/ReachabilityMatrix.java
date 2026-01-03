// Name:		 Logan Davis
// Class:	     CS 3305/W01
// Term:		 Fall 2025
// Instructor:   S. Perry
// Assignment:   9
// IDE Name:	 IntelliJ


import java.util.Scanner;
class ReachabilityMatrix{

    //read # of nodes (no more than 5)
    //this inputs the matrices size


public static void main(String[] args){

//scanner to get choices
Scanner scan =new Scanner(System.in);

//scanner to get node count
Scanner scanNodeCount =new Scanner(System.in);

//scanner to get edges
Scanner scanEdge =new Scanner(System.in);

int NodeCount =0;


int[][] matrix = null;


int choice = 0;
// do loop to iterate menu
do {
try {
//menu
    System.out.println();
    System.out.println("------MAIN MENU------");
    System.out.println("1. Enter graph data");
    System.out.println("2. Print outputs");
    System.out.println("3. Exit program");
    System.out.println();
    System.out.println("Enter option number:  ");
    choice = scan.nextInt();
    System.out.println();

//asks user for node count, creates the array/matrix (n X n)
if (choice == 1) {


    System.out.println();
    System.out.println("How many Nodes are in the graph?");
    NodeCount = scanNodeCount.nextInt();
    System.out.println();

//if user puts in value 5 or more, or less than 1 or more, tell them try again
    if (NodeCount > 5 || NodeCount <= 0) {
        System.out.println();
        System.out.println("Please Select eligible node count (1 - 5))");
        System.out.println();
    } else {
        //matrix that's nodeCount by nodeCount in size
        matrix = new int[NodeCount][NodeCount];

        // iterates through row
        for (int i = 0; i < NodeCount; i++) {
            //iterates each column per row
            for (int j = 0; j < NodeCount; j++) {
                System.out.println("Enter A" + (i + 1) + " [" + i + "," + j + "]");
                matrix[i][j] = scanEdge.nextInt();
                scanEdge.nextLine();
            }
        }
    }
}

//prints methods for matrix
else if(choice == 2){
    System.out.println();

    //input matrix
    System.out.println("Input Matrix: ");
    printMatrix(matrix);
    System.out.println();

    //reachabiltiy matrix
    System.out.println("Reachability Matrix:");
    printReachabilityMatrix(matrix);
    System.out.println();

    //in degrees matrix
    System.out.println("In-degrees:");
    printDegrees(matrix);
    System.out.println();

    //out degree matrix
    System.out.println("Out-degrees:");
    printOutDegrees(matrix);
    System.out.println();

    //self loops, cycles, paths of length 1, paths of length n, 1 to n, andcycyles 1 to n methods
    System.out.println();
    printSelfLoops(matrix);
    printCycles(matrix);
    printPathsOfLength1(matrix);
    printPathsOfLengthN(matrix);
    printPathsOfLength1ToN(matrix);
    printCyclesOfLength1ToN(matrix);
    System.out.println();



}

//else exit
else if(choice == 3){
    System.out.println();
    System.out.println("Exiting...");
    System.out.println();
}

//catches any invalid integer inputs
else{
    System.out.println();
    System.out.println("Invalid Input");
    System.out.println();
}
//catches all invalid inputs
}catch(Exception e){
    System.out.println();
    System.out.println("Invalid Input");
    scan.nextLine();
    System.out.println();
}
}while (choice !=3);
}


//nested for loops to print the matrix
public static void printMatrix(int[][] matrix){

     for(int i = 0; i <  matrix.length; i++)
     {
         //iterates each column per row
         for(int j = 0; j <  matrix.length; j++)
         {

             System.out.print(matrix[i][j] + " ");

         }
         System.out.println();
     }
 }



public static void printReachabilityMatrix(int[][] matrix) {
    int n = matrix.length;

    // creates matrices
    int[][] reachabilityMatrix = new int[n][n];
    int[][] powerMatrix = new int[n][n];


    //fills matrices with values from main matrix
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            powerMatrix[i][j] = matrix[i][j];
            reachabilityMatrix[i][j] = matrix[i][j];
        }
    }


    for (int k = 2; k <= n; k++) {
        powerMatrix = multiplyMatrices(powerMatrix, matrix);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                reachabilityMatrix[i][j] += powerMatrix[i][j];
            }
        }
    }


    printMatrix(reachabilityMatrix);
}

//in degrees is the sum of all j in each row(node) and prints it
public static void printDegrees(int[][] matrix){
   //iterate through each row
    for(int i = 0; i < matrix.length; i++){
        int inDegree = 0;

     //add each column in j
     for(int j = 0; j < matrix.length; j++){

         if (matrix[j][i] == 1) {
             inDegree++;   // count edges coming INTO node j
         }
     }
        System.out.println("Node " + (i+1) + " in-degree is " + inDegree);
     inDegree =0;
    }
}


//takes the sum of all i in each row and prints it
public static void printOutDegrees(int[][] matrix){
        //iterate through each row
        for(int i = 0; i < matrix.length; i++){
            int inDegree = 0;

            //add each column in j
            for(int j = 0; j < matrix.length; j++){

                if (matrix[i][j] == 1) {
                    inDegree++;   // count edges coming INTO node j
                }
            }
            System.out.println("Node " + (i+1) + " in-degree is " + inDegree);
            inDegree =0;
        }





}


//need to find if a node is 1 to itself
public static void printSelfLoops(int[][] matrix) {
    //iterate through each row
    int loopCounter =0;
    for (int i = 0; i < matrix.length; i++) {
      loopCounter += matrix[i][i];
    }
    System.out.println("Total number of self-loops:" + loopCounter);
}



public static void printCycles(int[][] matrix) {
int n = matrix.length;

int[][] power = new int[n][n];

for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        power[i][j] = matrix[i][j];
    }
}

for (int k = 2; k <= n; k++) {
    power = multiplyMatrices(power, matrix);
}

int cycles = 0;

for (int i = 0; i < n; i++) {
    cycles += power[i][i];
}

System.out.println("Total number of cycles of length " + n + " edges: " + cycles);
}

//just add all edges in matrix
public static void printPathsOfLength1(int[][] matrix) {
        int total = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                total += matrix[i][j];
            }
        }

        System.out.println("Total number of paths of length 1 edge: " + total);
    }


public static void printCyclesOfLength1ToN(int[][] matrix) {
    int n = matrix.length;

    int[][] power = new int[n][n];


    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            power[i][j] = matrix[i][j];
        }
    }

    int totalCycles = 0;


    for (int k = 1; k <= n; k++) {

        for (int i = 0; i < n; i++) {
            totalCycles += power[i][i];
        }


        if (k < n) {
            power = multiplyMatrices(power, matrix);
        }
    }

    System.out.println("Total number of cycles of length 1 to " + n + " edges: " + totalCycles);
}


public static void printPathsOfLengthN(int[][] matrix) {

    int n = matrix.length;
    int[][] power = new int[n][n];

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            power[i][j] = matrix[i][j];
        }
    }

    for (int k = 2; k <= n; k++) {
        power = multiplyMatrices(power, matrix);
    }

    int total = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            total += power[i][j];
        }
    }

    System.out.println("Total number of paths of length " + n + " edges: " + total);
}


public static void printPathsOfLength1ToN(int[][] matrix) {
    int n = matrix.length;

    int[][] power = new int[n][n];


    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            power[i][j] = matrix[i][j];
        }
    }

    int total = 0;


    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            total += power[i][j];
        }
    }


    for (int k = 2; k <= n; k++) {
        power = multiplyMatrices(power, matrix);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                total += power[i][j];
            }
        }
    }

    System.out.println("Total number of paths of length 1 to " + n + " edges: " + total);
}


//helper method
public static int[][] multiplyMatrices(int[][] a, int[][] b) {
    int n = a.length;
    int[][] result = new int[n][n];

    for (int i = 0; i < n; i++) {
        for (int j = 0; j < n; j++) {
            int sum = 0;
            for (int k = 0; k < n; k++) {
                sum += a[i][k] * b[k][j];
            }
            result[i][j] = sum;
        }
    }

    return result;
}

}
