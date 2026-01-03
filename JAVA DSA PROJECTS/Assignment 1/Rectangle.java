// Name:		  Logan Davis
// Class:	  CS 3305/W01
// Term:		  Fall 2025
// Instructor:   Sharon Perry
// Assignment:   1
// IDE Name:	  jGrasp

class Rectangle{


  //private fields
  private double width;
  private double height;


  //Non-Argument (default) constructor
  public Rectangle(){
   this.width=1.00;
   this.height=1.00;
  };


  //Constructor Method 
  public Rectangle(double width, double height){
    //takes in new width and sets it equal to new rectangles width
    this.width=width;
    
    //takes in new height and sets it equal to new rectangles height
    this.height=height;
    }; 


  //retieves the current width of the rectangle
  public double getWidth(){
    return this.width;
    };    


  //retieves the current width of the rectangle
  public double getHeight(){
    return this.height;
    };
    
    
   //this method returns the area of the rectangle by
   //this equation (width*height) 
   public double getArea(){
    return (this.width * this.height);
    };
    
    
   //this method returns the paremeter of the rectangle by
   //this equation ((width*2)+(height*2)) 
   public double getPerimeter(){
    return ((this.width * 2) + ( this.height * 2));
    };


    //this takes in the name of the rectangle, and returns
    // the name with it's width and height
        public String printRectangle(String objectName){
    String x = objectName + " is " + this.width +
           " units wide and " + this.height +" units high.";

    return x; //returns 

}
}

/*
 was unclear about the printing part so here is the method to print everything
       
        public String printRectangle(String objectName){
    String x = 
       objectName + ": \n"
       +"---------------- \n"
       +"Width:      " + getWidth()+ "\n"  //calls the getWidth method
       +"Height:     " + getHeight()+ "\n" //calls the getHeight method
       +"Area:       " + getArea()+ "\n"   //calls the getArea method
       +"Perimeter:  " + getPerimeter()+ "\n" //calls the getPerimeter method
       + "\n"
       + "Rectangle "  + objectName + " is " + this.width +
           " units wide and " + this.height +" units high.";

    return x; //returns 

}

    
*/