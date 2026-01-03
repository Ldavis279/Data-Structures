// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    8
// IDE Name:      Intellij

import java.util.Scanner;
public class HashFunctions {

public static int[] keys = {1234, 8234, 7867, 1009, 5438, 4312, 3420, 9487, 5418, 5299,
        5078, 8239, 1208, 5098, 5195, 5329, 4543, 3344, 7698, 5412,
        5567, 5672, 7934, 1254, 6091, 8732, 3095, 1975, 3843, 5589,
        5439, 8907, 4097, 3096, 4310, 5298, 9156, 3895, 6673, 7871,
        5787, 9289, 4553, 7822, 8755, 3398, 6774, 8289, 7665, 5523};



//hash table, first column stores keys while second stores probes (attempts)
public static int[][] table = new int[50][2];

public static void printTable(){
    System.out.println("---------------------------");
    System.out.println();
    System.out.println("Index\tKey\t\tprobes");


    for (int i = 0; i < 50; i++) {

        if (table[i][0] != -1){
            System.out.print( i +"\t\t"+ table[i][0] +"\t\t"+ table[i][1]);
            System.out.println();
        }

        else{
            System.out.println();
            System.out.print(i +"\t\t-\t\t-");
            System.out.println();

        }

    }
// System.out.println("Sum of probe values = "+sumProbes(array)+ " probes.");
    System.out.println();
    System.out.println("---------------------------");


}


// this iterates through the array and adds all the probes
public static int sumProbes(int[][] array){
int sum=0;
for (int i =0; i <  50; i++)
{
    sum += array[i][1];
}
return sum;
}

//prints the table adn the number of probes



public static void HF1(){
//reset the table
for (int i = 0; i < table.length; i++) {
    table[i][0] = -1; // -1 is an empty cell
    table[i][1] = 0;  // probe starts at 0
}


for(int key: keys){
    //index the key is going into
    int index = key % keys.length; //division method
    int probeCount =0;

    while(table[index][0] != -1){
        probeCount++;
        index = (index + 1) % table.length; //this checks next index
    }
    table[index][0] = key;
    table[index][1] = probeCount;
}
    printTable();
System.out.println("Sum of probe values = "+sumProbes(table)+ " probes.");

}


public static void HF2(){
//reset the table
for (int i = 0; i < table.length; i++) {
    table[i][0] = -1; // -1 is an empty cell
    table[i][1] = 0;  // probe starts at 0
}


for(int key: keys){
    //index the key is going into
    int index = key % keys.length; //division method
    int probeCount =0;

    while(table[index][0] != -1){
        probeCount++;
        index = (key % table.length + probeCount * probeCount) % table.length; //this checks next index
    }
    table[index][0] = key;
    table[index][1] = probeCount;
}
printTable();
System.out.println("Sum of probe values = "+sumProbes(table)+ " probes.");

}


//this method uses double hashing to turn key values into indexes/hashes
public static void HF3() {
//reset the table, put all values to -1 to check if its empty
    for (int i = 0; i < 50; i++) {
        table[i][0] = -1; // -1 is an empty cell
        table[i][1] = 0;  // probe starts at 0
    }

for (int key : keys) {
    int index = key % table.length; //division method
    int probeCount =0;
    int j = 1;
    int H2=30 - (key % 25);// this is the secondary hash function


    while(table[index][0] != -1 && probeCount < table.length) {
        probeCount++;
        index = (key % table.length + j * H2) % table.length;
        j++;
    }

//catches any numbers that don't fit in table
    if(probeCount >= 50){
        System.out.println("Unable to hash key "+ key +" to the table");
        continue;
    }

//inserts into table
    table[index][0] = key;
    table[index][1] = probeCount;

}

    printTable();
    System.out.println("Sum of probe values = " + sumProbes(table) + " probes.");
}



//I used the multiplication method, I used a constant x, which (0 < x < 1) is used to
// multiply the key. I then multiply all key times x module 1 by the size of
// table
//
//h(k)=⌊sizeOfTable(k * x % 1)⌋
public static void HF4(){
//reset the table
        for (int i = 0; i < table.length; i++) {
            table[i][0] = -1; // -1 is an empty cell
            table[i][1] = 0;  // probe starts at 0
        }

        for(int key: keys){
            //index the key is going into
            double index = 50 * ((key * 0.99) % 1); //multiplication method
            int intIndex = (int)Math.floor(index);
            int probeCount =0;

            while(table[intIndex][0] != -1 &&  probeCount < table.length){
                probeCount++;
                intIndex = (key % table.length + probeCount * probeCount) % table.length; //this checks next index
            }
            table[intIndex][0] = key;
            table[intIndex][1] = probeCount;
        }
        printTable();
        System.out.println("Sum of probe values = "+sumProbes(table)+ " probes.");

    }







public static void main(String[] args){

//menu scanner
Scanner scan = new Scanner(System.in);

//menu choice type
int choice=0;

do {
try {
//menu
System.out.println("----------------MAIN MENU---------------");
System.out.println("1. Run HF1 (Division method with Linear Probing)");
System.out.println("2. Run HF2 (Division method with Quadratic Probing)");
System.out.println("3. Run HF3 (Division method with Double Hashing)");
System.out.println("4. Run HF4 (Student Designed HF)");
System.out.println("5. Exit program");
System.out.println();
System.out.print("Enter option number:  ");
choice = scan.nextInt();


//asks user to enter the data type they want for their PQ_heap
if (choice == 1) {
System.out.println();
System.out.println();
System.out.println("Hash table resulted from HF1:");
System.out.println();
HF1();
System.out.println();
System.out.println();
}


else if (choice == 2) {
System.out.println();
System.out.println();
System.out.println("Hash table resulted from HF2:");
System.out.println();
HF2();
System.out.println();
System.out.println();
}


else if (choice == 3) {
System.out.println();
System.out.println();
System.out.println("Hash table resulted from HF3:");
System.out.println();
HF3();
System.out.println();
System.out.println();
}


else if (choice == 4) {
    System.out.println();
    System.out.println();
    System.out.println("Hash table resulted from HF4:");
    System.out.println();
    HF4();
    System.out.println();
    System.out.println();
}


//Exits the program if users picks 5
else if (choice == 5) {
System.out.println();
System.out.println("Exiting...");
System.out.println();
}

else{
System.out.println("\n\nInvalid Option Choice. \n\n");
}

}
catch(Exception e) {
System.out.println("\n\nInvalid Option Choice. \n\n"+ e);
scan.nextLine();
}
}while(choice != 5);
}






}
