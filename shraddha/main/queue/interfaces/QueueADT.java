package shraddha.main.queue.interfaces;

/*
 * Generic Queue Abstract Data Type (ADT)
 * Defines standard operations for any queue implementation
 * @param <T> the type of elements stored in the queue
 */
public interface QueueADT<T> {

    /*
     * Inserts an element into the queue
     * @param data element to be added
     */
    void enqueue(T data);

    /*
     * Removes and returns the front element of the queue
     * @return removed element
     */
    T dequeue();

    /**
     * Returns the front element without removing it
     * @return front element
     */
    T peek();

    /*
     * Checks if the queue is empty
     * @return true if empty, false otherwise
     */
    boolean isEmpty();

    /*
     * Checks if the queue is full (for fixed-size queues)
     * @return true if full, false otherwise
     */
    boolean isFull();

    /*
     * Returns the number of elements in the queue
     * @return size of queue
     */
    int size();
}
