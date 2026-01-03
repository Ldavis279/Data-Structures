// Name:		  Logan Davis
// Class:	  CS 3305/W01
// Term:		  Fall 2025
// Instructor:   Sharon Perry
// Assignment:   1
// IDE Name:	  jGrasp

//import class scanner to get input from user
import java.util.Scanner;
public class TestRectangle {
 
  /* 
    this function takes in the rectangle object and its name
    and returns thew information in a neat format 
  */
  static String rectangleInfo(Rectangle r, String rectangleName)
  {
    String x = 
       rectangleName + ": \n"
       +"---------------- \n"
       +"Width:      " + r.getWidth()+ "\n"  //calls the getWidth method
       +"Height:     " + r.getHeight()+ "\n" //calls the getHeight method
       +"Area:       " + r.getArea()+ "\n"   //calls the getArea method
       +"Perimeter:  " + r.getPerimeter()+ "\n" //calls the getPerimeter method
       + "\n"
       + r.printRectangle(rectangleName); //calls 
    return x;
  } 
  
  
  

  public static void main(String[] args) {
    //create variables to hold width and height
    //also create scanner to get inputs from user
    double width,height;
    Scanner scan= new Scanner(System.in);
    
    //ask user for a width and height for thier rectangle    
    System.out.println("Please enter a width and a Height for your rectangle");
    System.out.println("NOTE: Enter a number only. \n");
    
    //get width and height from user
    System.out.print("Width: ");
    width = scan.nextDouble();
    System.out.print("Height: ");
    height = scan.nextDouble();
    System.out.println();
    
    // creating 2 rectangle objects from the rectangles class
    Rectangle myRectangle = new Rectangle();
    Rectangle yourRectangle = new Rectangle(width,height);
    
    //Testing getWdith and getHeight
    System.out.println("Testing method getWidth() on object yourRectangle: ");
    System.out.println("yourRectangle width is: " + yourRectangle.getWidth());
    System.out.println();
    System.out.println("Testing method getWidth() on object yourRectangle: ");
    System.out.println("yourRectangle height is: " + yourRectangle.getHeight());
    System.out.println();
    
    //testing getArea adn getPerimeter
    System.out.println("Testing method getArea() on object yourRectangle: ");
    System.out.println("yourRectangle area is: " + yourRectangle.getArea());
    System.out.println();
    System.out.println("Testing method getPerimeter() on object yourRectangle: ");
    System.out.println("yourRectangle perimeter is: " + yourRectangle.getPerimeter());
    System.out.println();
    
    
    //this calls the print rectangle method and returns the
    //name of the rectangle and the height and width values
    
    System.out.println("Testing method printRectangle() on object myRectangle: ");
    System.out.println(rectangleInfo(myRectangle,"myRectangle"));
    System.out.println();
    System.out.println("Testing method printRectangle() on object yourRectangle: ");
    System.out.println( rectangleInfo(yourRectangle,"yourRectangle"));

    System.exit(0);
  }
}  
  /*
  if it was the other method that printed everything it would be 
  
    System.out.println("Testing method printRectangle() on object myRectangle: ");
    System.out.println(myRectangle.printRectangle(myRectangle)));
    System.out.println();
    System.out.println("Testing method printRectangle() on object yourRectangle: ");
    System.out.println(yourRectangle.printRectangle(yourRectangle));
  
  */