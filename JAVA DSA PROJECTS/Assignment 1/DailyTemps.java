// Name:		  Logan Davis
// Class:	  CS 3305/W01
// Term:		  Fall 2025
// Instructor:   Sharon Perry
// Assignment:   1
// IDE Name:	  jGrasp

class DailyTemps{

//field that stores the tempatures for each day of the week
private int[] dailyTempArray = new int[7];
//holds the names of each day of the week
private String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};


//constructor that initializes the weekly tempature
public DailyTemps(int[] temps){
 dailyTempArray=temps;
} 


//updates the tempature on specific day chosen
public void setTemp(int day, int temp) {    
  dailyTempArray[day] = temp; //changes temp on that day
}



//Counts and returns the number of days below 32
public int Freezing(){
  int freezingDayCount=0; //holds number of days below 32
  for (int i =0; i<7; i++) //cycles through the days
  {
    if(dailyTempArray[i] <= 32) //checks the temp of each day and compare to 32
    {
      freezingDayCount++; //adds number of days below 32

    }
  }
  return freezingDayCount; //returns the number of days below 32
}


//finds and returns the warmest day of the week
public String Warmest() {
    int tempComparison = Integer.MIN_VALUE;// used to compare to all temps
    int warmestDay = 0;//used to save the day's number to return actual day string

    for (int i = 0; i < 7; i++) { //cycles through temps
        if (dailyTempArray[i] > tempComparison) {//compares temps from previous cycles
            tempComparison = dailyTempArray[i];//updates new highest temp to compare
            warmestDay = i;//saves the index of the day with highest temp
            
        }
    }

       return days[warmestDay];
}


//returns the formatted string of days and thier temps
public String printTemps(){
  String theWeeksTemps="";
    for(int i = 0; i < 7; i++)
  {
    theWeeksTemps+= days[i] + "         " + dailyTempArray[i] +"\n";
  }
  return theWeeksTemps;
}

}