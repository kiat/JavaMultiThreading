package edu.utexas.austin.cs378.producerConsumer;

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer(5);

        Thread producer1 = new Producer(buffer, "Producer-1");
        Thread consumer1 = new Consumer(buffer, "Consumer-1");

        producer1.start();
        consumer1.start();
    }
}
