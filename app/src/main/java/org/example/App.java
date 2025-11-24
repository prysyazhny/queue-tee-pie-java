package org.example;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        System.out.println(new App().getGreeting());

        // Create a bunch of objects that conform to the Cutie interface
        Puppy puppy = new Puppy();
        Kitty kitty = new Kitty();
        PygmyMarmoset marmoset = new PygmyMarmoset();

        // Create a queue data structure (max size 3 by default)
        QueueTees queue = new QueueTees();

        // The size of the queue should equal zero since there are no objects in it
        System.out.println(queue.size());

        // Add the cuties to the queue
        queue.enqueue(puppy);
        queue.enqueue(kitty);
        queue.enqueue(marmoset);

        // Try to add one more to show the "queue is full" message (optional)
        // queue.enqueue(puppy); // Uncomment to test overflow behavior

        // The size of the queue should equal three since there are three objects in it
        System.out.println(queue.size());

        // The first dequeue should return the puppy
        Cutie c1 = queue.dequeue();
        // The second dequeue should return the kitty
        Cutie c2 = queue.dequeue();
        // The third dequeue should return the pygmy marmoset
        Cutie c3 = queue.dequeue();

        // Optionally print them out if Cutie / the subclasses have a nice toString()
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
    }
}