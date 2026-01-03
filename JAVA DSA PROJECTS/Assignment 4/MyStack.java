// Name:	      Logan Davis
// Class:	      CS 3305/W01
// Term:		  Fall 2025
// Instructor:    S. Perry
// Assignment:    4
// IDE Name:	  Intellij

public  class MyStack<E>
{
    public Node StackName;

    //constructor method to create a stack object with a specific name.
    public MyStack() {
        StackName = null;
    }


    //this would be stack's push(), which adds the node to the top of the stack
    public void push(E data) {

        //If node is empty, set the first node and add it to the Stack
        if(this.StackName==null)
        {
            StackName=new Node(data); //makes first node and sets it equal to StackName (the top)
        }
        //else create the node, then make its next reference equal the first node
        else
        {
            //create temporary stack that has first node
            Node temp = StackName;
            //Create new Node with data
            Node newNode = new Node(data);
            //Use newNode and point its next to equal the first node
            newNode.next = temp;
            //make StackName equal the new node which is already connected to the rest of the stack
            StackName=newNode;
        }


    }


    //this would be pop(), prints first nodes data, then removes it by changing head/top
    public E pop() {
        //temp to hold value in first node to change head in list before returning
        E theData = StackName.data;

        //makes the StackName (header/top) point at second node, making it first
        StackName = StackName.next;

       //returns the data from saved temp theData
        return theData;

    }


    //this would be peek(), prints first nodes data
    public void peek() {
        //prints the data that is on top of the stack
        System.out.println(StackName.data);
    }


    //return the size of the stack by count Nodes in linked list
    public int size() {

        int listSize= 0;
        //make temp node to iterate through list
        Node temp = StackName;

        //if there is no nodes, return zero
        if(temp == null)
        {
            return 0;
        }

        //iterate through stack (linked list), counting each time before next = null
        while(temp.next != null){
            temp=temp.next;
            listSize++;
        }
        return listSize + 1;// add one to count for the first one
    }


    //Check if stack is empty by using size() == 0
    public boolean isEmpty(){
        //returns true if it does equal, else its false
        return size() == 0;
    }


    //method to print out the list
    public void printStack()
    {
        //create temp make it equal stackName to cycle through the stack(Linked List)
        Node temp;
        temp = StackName;
        //keeps printing data in node until it reaches last node
        while (temp != null)
        {
            //prints out current data then goes to next node
            System.out.print(temp.data + "   ");
            temp = temp.next;
        }
    }

    //class to create nodes as objects
    private class Node
    {
        private E data;  //data field
        private Node next; //link field

        public Node(E item) //constructor method
        {
            data = item;
            next = null;
        }
    }
}




