import java.util.Scanner;

public class insert_and_delete_operation_on_list {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static class SCLL {
        Node head = null;
        Node tail = null;

        // Create list
        void create(int n, Scanner sc) {
            for (int i = 0; i < n; i++) {
                System.out.print("Index " + i + " : ");
                int value = sc.nextInt();
                Node newNode = new Node(value);

                if (head == null) {
                    head = tail = newNode;
                    tail.next = head;
                } else {
                    tail.next = newNode;
                    newNode.next = head;
                    tail = newNode;
                }
            }
        }

        // Insert at start
        void insertAtStart(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = tail = newNode;
                tail.next = head;
                return;
            }
            newNode.next = head;
            head = newNode;
            tail.next = head; // maintain circular link
        }

        // Insert at end
        void insertAtEnd(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = tail = newNode;
                tail.next = head;
                return;
            }
            tail.next = newNode;
            newNode.next = head;
            tail = newNode;
        }

        // Delete at start
        void deleteAtStart() {
            if (head == null) {
                System.out.println("List is empty, nothing to delete.");
                return;
            }
            if (head == tail) { // only one node
                head = tail = null;
                return;
            }
            head = head.next;
            tail.next = head;
        }

        // Delete at end
        void deleteAtEnd() {
            if (head == null) {
                System.out.println("List is empty, nothing to delete.");
                return;
            }
            if (head == tail) { // only one node
                head = tail = null;
                return;
            }
            Node temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            temp.next = head;
            tail = temp;
        }

        // Display list
        void display() {
            if (head == null) {
                System.out.println("List is empty.");
                return;
            }
            Node temp = head;
            do {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            } while (temp != head);
            System.out.println("(back to head)");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SCLL list = new SCLL();

        System.out.print("Enter length of list: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");
        list.create(n, sc);

        System.out.println("\nInitial Circular Linked List:");
        list.display();

        System.out.print("\nEnter value to insert at start: ");
        int val1 = sc.nextInt();
        list.insertAtStart(val1);
        list.display();

        System.out.print("\nEnter value to insert at end: ");
        int val2 = sc.nextInt();
        list.insertAtEnd(val2);
        list.display();

        System.out.println("\nDeleting from start...");
        list.deleteAtStart();
        list.display();

        System.out.println("\nDeleting from end...");
        list.deleteAtEnd();
        list.display();
    }
}
