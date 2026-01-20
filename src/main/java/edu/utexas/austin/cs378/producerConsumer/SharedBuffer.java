package edu.utexas.austin.cs378.producerConsumer;

import java.util.LinkedList;
import java.util.Queue;

class SharedBuffer {
    private final Queue<Integer> queue = new LinkedList<>();
    private final int capacity;
    private final Object lock = new Object();

    public SharedBuffer(int capacity) {
        this.capacity = capacity;
    }

    // Producer adds data to the queue
    public void produce(int value) throws InterruptedException {
        synchronized (lock) {
            while (queue.size() == capacity) {
                System.out.println(Thread.currentThread().getName()
                        + " waiting: queue is full");
                lock.wait();
            }

            queue.add(value);
            System.out.println(Thread.currentThread().getName()
                    + " produced: " + value);

            lock.notifyAll(); // notify consumers
        }
    }

    // Consumer removes data from the queue
    public int consume() throws InterruptedException {
        synchronized (lock) {
            while (queue.isEmpty()) {
                System.out.println(Thread.currentThread().getName()
                        + " waiting: queue is empty");
                lock.wait();
            }

            int value = queue.remove();
            System.out.println(Thread.currentThread().getName()
                    + " consumed: " + value);

            lock.notifyAll(); // notify producers
            return value;
        }
    }
}
