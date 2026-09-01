import java.util.Deque;
import java.util.LinkedList;

public class  DequeImplementation{
    public static void main(String[] args) {
        Deque<Integer> dq = new LinkedList<>();

        // Add elements at rear
        dq.addLast(5);
        dq.addLast(6);
        dq.addLast(7);
        dq.addLast(8);
        System.out.println("Initial Deque: " + dq);

        // Add element at front and rear
        dq.addFirst(1);
        dq.addLast(111);
        System.out.println("After adding at both ends: " + dq);

        // Peek elements
        System.out.println("Front element: " + dq.peekFirst());
        System.out.println("Rear element: " + dq.peekLast());

        // Remove elements from both ends
        dq.removeFirst();
        dq.removeLast();
        System.out.println("After removing from both ends: " + dq);
    }
}
