package edu.utexas.austin.cs378.producerConsumer;

class Producer extends Thread {
    private final SharedBuffer buffer;

    public Producer(SharedBuffer buffer, String name) {
        super(name);
        this.buffer = buffer;
    }

    @Override
    public void run() {
        int value = 1;
        try {
            while (value <= 10) {
                buffer.produce(value);
                value++;
                Thread.sleep(400); // simulate work
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
