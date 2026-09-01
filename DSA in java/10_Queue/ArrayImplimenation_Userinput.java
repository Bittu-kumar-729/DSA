import java.util.Scanner;

public class ArrayImplimenation_Userinput {
    public static class queueA {
        int f = -1;    // front pointer
        int r = -1;    // rear pointer
        int size = 0;
        int[] arr = new int[100];

        // Add element to queue
        public void add(int x) {
            if (r == arr.length - 1) {
                System.out.println("Queue is full");
                return;
            }
            if (f == -1) {   // first element
                f = r = 0;
                arr[r] = x;
            } else {
                r++;
                arr[r] = x;
            }
            size++;
        }

        // Remove element from queue
        public int remove() {
            if (size == 0) {
                System.out.println("Queue is empty!");
                return -1;
            }
            int val = arr[f];
            f++;
            size--;
            return val;
        }

        // Peek element (front element)
        public int peek() {
            if (size == 0) {
                System.out.println("Queue is empty!");
                return -1;
            }
            return arr[f];
        }

        // Display all elements
        public void Display() {
            if (size == 0) {
                System.out.println("Queue is empty!");
            } else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        queueA q = new queueA();
        int choice;

        do {
            System.out.println("\n--- Queue Menu ---");
            System.out.println("1. Add element");
            System.out.println("2. Remove element");
            System.out.println("3. Peek element");
            System.out.println("4. Display queue");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter value to add: ");
                    int val = sc.nextInt();
                    q.add(val);
                }

                case 2 -> {
                    int removed = q.remove();
                    if (removed != -1) {
                        System.out.println("Removed: " + removed);
                    }
                }
                case 3 -> { 
                    int peekVal = q.peek();
                    if (peekVal != -1) {
                        System.out.println("Front element is: " + peekVal);
                    }
                }

                case 4 -> {
                    System.out.print("Queue: ");
                    q.Display();
                }

                case 5 ->
                    System.out.println("Exiting...");
                    

                default ->
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        
    }
}
