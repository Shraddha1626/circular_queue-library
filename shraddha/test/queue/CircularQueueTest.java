package shraddha.test.queue;

public class CircularQueueTest {
    public static void main(String[] args) {

        CircularQueue<Integer> q = new CircularQueue<>(3);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println(q.dequeue()); // 10

        q.enqueue(40);

        System.out.println(q.peek()); // 20
    }
}
