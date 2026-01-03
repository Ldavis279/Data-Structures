// Name:          Logan Davis
// Class:         CS 3305/W01
// Term:          Fall 2025
// Instructor:    S. Perry
// Assignment:    7
// IDE Name:      Intellij


// Generic code for class priority_queue_heap for Assignment 7

import java.util.ArrayList;

public class PQ_heap <E extends Comparable<E>>
{

    private  Heap<E> heap = new Heap<E>();

    // Constructor method
    PQ_heap() {

    };

    // Return true if priority queue is empty; otherwise return false
    public boolean is_empty() {
        // if the heap is zero we return true for is empty, else its false
        if (heap.getSize()==0) {
            return true;}
        else{
            return false;
        }
    };

    // Return true if priority queue is full; otherwise return false
    public boolean is_full() {
        //if else statement saying if size is equal to heap capacity (100)
        if (heap.getSize() == heap.getCapacaity())
        {
            return true;
        }
        else {
            return false;
        }
    };

    // Return (don't remove) the front element from the priority queue
    // Precondition: priority queue is not empty.
    public E front() {
        // make a copy of heap.remove, then add it back and return it
       E temp = heap.peek();
        return temp;
    };

    // return number of elements in the queue
    public int size() {
        //does heap get size method and returns value
        return heap.getSize();
    };

    // Remove the largest value from this priority queue and return it.
    // Precondition: priority queue is not empty.
    public E dequeue() {
        return heap.remove();
    };

    // Inserts the 'value' into the priority queue.
    // Precondition: priority queue is not full
    public void enqueue(E value) {
       heap.add(value);
    };

    public void PQprint(){
       heap.print();
    }
};




