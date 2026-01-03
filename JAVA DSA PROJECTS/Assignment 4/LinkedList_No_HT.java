// Name:	      Logan Davis
// Class:	      CS 3305/W01
// Term:		  Fall 2025
// Instructor:    S. Perry
// Assignment:    4
// IDE Name:	  Intellij

/*
  This class define a linked list that stores integer values.
  The class does NOT use Head and Tail pointer as the textbook class does.
*/

public class LinkedList_No_HT
{
    public Node ListName;

    //constructor method to create a list object with a specific name.
    public LinkedList_No_HT()
    {
        ListName = null;
    }

    //method add node to end of list
    public void addLastNode(int data)
    {
        if (ListName == null)
            ListName = new Node(data); //one node list
        else
        {
            Node temp = ListName;
            while (temp.next != null)
            {
                temp = temp.next;
            }

            temp.next = new Node(data); //link new node as last node
        }
    }

    //======== Your part to complete for this assignment =========

    //method #1: add first node
    public void addFirstNode(int data) {

        //If node is empty, set the first node and add it to the list
        if(this.ListName==null)
        {
            ListName=new Node(data); //makes first node and sets it equal to ListName (the header)
        }
        //else create the node, then make its next reference equal the first node
        else
        {
            //create temporary list that has first node
            Node temp = ListName;
            //Create new Node with data
            Node newNode = new Node(data);
            //Use newNode and point its next to equal the first node
            newNode.next = temp;
            //make ListName equal the new node which is already connected to the rest of the list
            ListName=newNode;
        }


    }


    //method #2: add node at index
    public void addAtIndex(int index, int data) {

        //create new node for adding at index
        Node newNode = new Node(data);

        //Temp List to create new list with added node
        Node temp= ListName;

        if(index ==0 )
        {
            addFirstNode(data);
        }

        else {
            //then find the index you want new node to be
            for (int i = 0; i < index - 1; i++) {
                //go through list until you get to node before index (index-1)
                temp = temp.next;
            }

            //connect new node to next node, do this first if not the chain will be lost
            newNode.next = temp.next;

            //now we need to change the reference next of current node to equal new node
            temp.next = newNode;
        }
    }


    //method #3: remove first node
    public void removeFirstNode() {
        //makes the listName (header) point at second node, making it first
        ListName = ListName.next;
    }


    //method #4: remove last node
    public void removeLastNode() {
        //cycle til 2nd before last node (last nodes next will == null)
        Node temp = ListName;

        //if list has only one node just call remove first node
        if(temp.next == null){removeFirstNode();}

        //else checks if the next, next node is null to stop at the node before the node needing to be removed
        else{
            while(temp.next.next != null)
            {
                temp=temp.next;
            }
            temp.next=null; //then points the node before node's next to equal null, removing the last node from the link
        }
    }


    //method #5: remove node at index
    public void removeAtIndex(int index)
    {
        //make temp to go through list
        Node temp = ListName;

        //if index is 0, just calls remove first method
        if( index==0) {removeFirstNode();}

        else{
            //traverse through list get to node before index
            for (int i = 0; i < index-1; i++)
            {
                temp = temp.next;
            }

            //now change the reference next to point at the next, next node. (node past node we want to get rid of)
            temp.next = temp.next.next;
        }

    }

    //method #6: countNodes
    public int countNodes()
    {

        int listSize= 0;
        //make temp node to iterate through list
        Node temp = ListName;

        //if there is no nodes, return zero
        if(temp == null)
        {
            return 0;
        }

        //iterate through linked list, counting each time before next = null
        while(temp.next != null){
            temp=temp.next;
            listSize++;
        }
        return listSize + 1;// add one to count for the first one
    }


    //method #7: printInReverse (must be a Recursive method)
    public void printInReverseRecursive(Node L)
    {
        //base case, if node next value is null, we have reached the end. print current node value adn work back up
        if (L.next == null) { System.out.print(L.data + "  "); return;}

        //recursive call to check if next value is null
        printInReverseRecursive(L.next);
        System.out.print(L.data + "  "); //when the recursive call is coming back, this prints the current value before going a step closer to the start
    }

    //================= end of your part ==============

    //method to print out the list
    public void printList()
    {
        Node temp;
        temp = ListName;
        while (temp != null)
        {
            System.out.print(temp.data + "   ");
            temp = temp.next;
        }
    }

    //class to create nodes as objects
    private class Node
    {
        private int data;  //data field
        private Node next; //link field

        public Node(int item) //constructor method
        {
            data = item;
            next = null;
        }
    }
}


