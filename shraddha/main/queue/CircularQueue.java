package shraddha.main.queue;

import interfaces.QueueADT;
import shraddha.main.queue.exceptions.*;

public class CircularQueue<T> implements QueueADT<T> {

    private Object[] arr;
    private int front, rear, size, capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        arr = new Object[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    @Override
    public void enqueue(T data) {
        if (isFull()) {
            throw new QueueFullException("Queue is full");
        }
        rear = (rear + 1) % capacity;
        arr[rear] = data;
        size++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new QueueEmptyException("Queue is empty");
        }
        T value = (T) arr[front];
        front = (front + 1) % capacity;
        size--;
        return value;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new QueueEmptyException("Queue is empty");
        }
        return (T) arr[front];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == capacity;
    }

    @Override
    public int size() {
        return size;
    }
}
