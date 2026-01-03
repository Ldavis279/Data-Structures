// Name:		  Logan Davis
// Class:	  CS 3305/W01
// Term:		  Fall 2025
// Instructor:   Sharon Perry
// Assignment:   1
// IDE Name:	  jGrasp


public class TestTemps{

    public static void main(String[] args) {
    //array of temps to put into class DailyTemps 
      int[] arrayTemp={ 32,33,5,90,11,90,55};
    
     //creates the daily temp variable and takes in an array of temps
      DailyTemps dailytemps= new DailyTemps(arrayTemp);
      
      //testing if print temps method works
      System.out.println("Testing method printTemp: \n" + dailytemps.printTemps());
      
     //testing if print Freezing method works 
      System.out.println("Testing method Freezing: \n" 
      + "Number of Freezing Days: " + dailytemps.Freezing());
      System.out.println();
      
      //testing if print Warmest method works 
      System.out.println("Testing method Warmest: \n" 
      + "Warmest day of the week: " + dailytemps.Warmest());
      System.out.println();
      System.out.println();
      System.out.println();
      
      //testing if set temps method works
      System.out.print("Testing method setTemp: \n");
      dailytemps.setTemp(0,999);
      System.out.println(dailytemps.printTemps());
      
      //testing if freeze method updates
      System.out.println("Testing method Freezing: \n" 
      + "Number of Freezing Days: " + dailytemps.Freezing());
      System.out.println();
      
      //teesting if warmest day method updates
       System.out.println("Testing method Warmest: \n" 
       + "Warmest day of the week: "  + dailytemps.Warmest());
      System.out.println();
      System.exit(0);
     
   }
    
    
}    