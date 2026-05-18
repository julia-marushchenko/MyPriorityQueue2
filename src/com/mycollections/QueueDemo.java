/**
 *  Java program to demonstrate Queue implementation with PriorityQueue.
 */

package com.mycollections;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 *  QueueDemo class.
 */
public class QueueDemo {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a queue.
        Queue q = new PriorityQueue();
        System.out.println("The values in q are " + q); // Output: The values in q are []

        // Adding elements to the q.
        q.add(1);
        q.add(4);
        q.add(4);
        q.add(2);
        q.add(8);
        q.add(5);

        System.out.println("The values in q after insertion are " + q); // Output: The values in q after insertion
                                                                       // are [1, 2, 4, 4, 8, 5]

        // Using peek() method.
        System.out.println("Peek() method returns: " + q.peek()); // Output: Peek() method returns: 1

        System.out.println("The values in q after peek() are " + q); // Output: The values in q after insertion
                                                                    // are [1, 2, 4, 4, 8, 5]

        // Using poll() method.
        System.out.println("Poll() method returns: " + q.poll());   // Output: 1
        System.out.println("The values in q after poll() are " + q); // Output: The values in q after poll()
                                                                    // are [2, 4, 4, 5, 8]

        // Using remove() method.
        System.out.println("Remove() method returns: " + q.poll());   // Output: 2
        System.out.println("The values in q after remove() are " + q); // Output: The values in q after insertion
                                                                      // are [4, 5, 4, 8]

    }
}