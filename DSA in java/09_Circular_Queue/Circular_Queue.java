public class Circular_Queue {
    public static class CQueue {
        int[] arr;      // array for queue
        int front;      // front pointer
        int rear;       // rear pointer
        int size;       // current size
        int capacity;   // max capacity

        // constructor
        CQueue(int n) {
            arr = new int[n];
            front = -1;
            rear = -1;
            size = 0;
            capacity = n;
        }

        // add element
        public void add(int x) {
            if ((rear + 1) % capacity == front) {
                System.out.println("Queue is FULL!");
                return;
            }
            if (front == -1) { // empty case
                front = 0;
            }
            rear = (rear + 1) % capacity;
            arr[rear] = x;
            size++;
        }

        // remove element
        public int remove() {
            if (size == 0) {
                System.out.println("Queue is EMPTY!");
                return -1;
            }
            int val = arr[front];
            if (front == rear) { // only 1 element
                front = rear = -1;
            } else {
                front = (front + 1) % capacity;
            }
            size--;
            return val;
        }

        // peek element
        public int peek() {
            if (size == 0) {
                System.out.println("Queue is EMPTY!");
                return -1;
            }
            return arr[front];
        }

        // display queue
        public void display() {
            if (size == 0) {
                System.out.println("Queue is EMPTY!");
                return;
            }
            System.out.print("Queue: ");
            int i = front;
            while (true) {
                System.out.print(arr[i] + " ");
                if (i == rear) break;
                i = (i + 1) % capacity;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CQueue q = new CQueue(5); // queue capacity = 5

        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);   // Queue is FULL after this

        q.display();

        System.out.println("Removed: " + q.remove());
        q.display();

        q.add(60);  // adding again after remove
        q.display();

        System.out.println("Peeked: " + q.peek());
    }
}
