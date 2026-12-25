



// Q1. Finding the nth node from the last of linked list:
/*
public class Q01{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

        public  static Node nthNode(Node head, int n){
            int size=0;
            Node temp = head;

            while(temp!=null){
                size++;
                temp = temp.next;

            }
            int m = size-n+1;      // mth node from start:
            temp = head;  //again intialise temp = head bcz in while loop temp goes to null , so it store null
            for(int i=1;i<=m-1;i++){
                temp=temp.next;
                // When i = 1, temp moves to the 2nd node.
                // When i = 2, temp moves to the 3rd node.
                // Stop when i = m - 1, so finally temp is at the mth node
            }
            return temp;
        }
    
    
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(50);
        Node c = new Node(35);
        Node d = new Node(15);
        Node e = new Node(25);

        a.next=b;
        b.next=c;
        c.next=d;
        d.next=e;

        //Node q =nthNode(a,2);
        //System.out.println("the second last elemnt is "+q.data);
        Node q =nthNode(a,4);
        System.out.println("the fourth last elemnt is "+q.data);
    }
}
*/




// take input from user:
/*
import java.util.Scanner;
public class Q01{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public  static Node nthNode(Node head, int x){
            int size=0;
            Node temp = head;

            while(temp!=null){
                size++;
                temp = temp.next;

            }
            int m = size-x+1;      // mth node from start:
            temp = head;  //again intialise temp = head bcz in while loop temp goes to null , so it store null
            for(int i=1;i<=m-1;i++){
                temp=temp.next;
                // When i = 1, temp moves to the 2nd node.
                // When i = 2, temp moves to the 3rd node.
                // Stop when i = m - 1, so finally temp is at the mth node
            }
            return temp;
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;
        Node tail = null;
        

        System.out.print("enter the length of linkedlist : ");
        int n = sc.nextInt();

        System.out.println("enter the element of linkedlist :");
        for(int i=0;i<n;i++){
            System.out.print("enter "+ i +" element : ");
            int value=sc.nextInt();
            Node newNode = new Node(value);

            if(head == null){
                head=tail=newNode;
            }
            else{
                tail.next = newNode;
                tail = newNode;
            }
        }
        System.out.print("enter the node that you want to print from last :");
        int p=sc.nextInt();
        Node result = nthNode(head, p);

        if(result!=null){
            System.out.println("the "+ p+"th node from the end is :"+ result.data);
            
        }
        else{
            System.out.println("invalid p(greather than length if list :)");
        }
    }
}

*/











import java.util.Scanner;

public class Q01 {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node nthNode(Node head, int x) {
        int size = 0;
        Node temp = head;

        // Count size of list
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        int m = size - x + 1; // mth node from start
        if (m <= 0) {
            return null; // invalid case
        }

        temp = head; // reset pointer
        for (int i = 1; i <= m - 1; i++) {
            temp = temp.next;
        }
        return temp;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null;
        Node tail = null;

        System.out.print("Enter the length of linked list: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements of linked list:");
        for (int i = 0; i < n; i++) {   // ✅ corrected loop
            System.out.print("Enter " + i + " element: ");
            int value = sc.nextInt();
            Node newNode = new Node(value);

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.print("Enter the node position from last to print: ");
        int p = sc.nextInt();

        Node result = nthNode(head, p);  // ✅ corrected

        if (result != null) {
            System.out.println("The " + p + "th node from the end is: " + result.data);
        } else {
            System.out.println("Invalid p (greater than length of list).");
        }

        sc.close();
    }
}
