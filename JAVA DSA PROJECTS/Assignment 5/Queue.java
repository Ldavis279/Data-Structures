// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    5
// IDE Name:      Intellij

public class Queue<E> {
public Node QueueName;


//constructor method to create a list object with a specific name.
public Queue()
{
    QueueName = null;
}



//method add node to end of Queue(List)
public void enqueue(E data) {
    if (QueueName == null)
        QueueName = new Node(data); //one node Queue(List)
    else
    {
        Node temp = QueueName;
        while (temp.next != null)
        {
            temp = temp.next;
        }

        temp.next = new Node(data); //link new node as last node
    }
}




//dequeue, takes node from front/first of the list removes it
public E dequeue() {
    //makes the listName (header) point at second node, making it first
    E data = QueueName.data;
    QueueName = QueueName.next;
    return data;
}





//front(), this would be peek(), prints first nodes data
public void front(){
    //prints the data that is on front of the stack
    System.out.println(QueueName.data);
}




//Check if stack is empty by using size() == 0
public boolean isEmpty(){
    //returns true if it does equal, else its false
    return getSize() == 0;
}




//getSize, this counts the amount of nodes in the Queue and returns the number
public int getSize()
{
    int listSize= 0;
    //make temp node to iterate through list
    Node temp = QueueName;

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



//method to print out the list
public void printQueue()
{
    Node temp;
    temp = QueueName;
    while (temp != null)
    {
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
