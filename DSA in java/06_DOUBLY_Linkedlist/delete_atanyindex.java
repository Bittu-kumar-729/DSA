
import java.util.Scanner;
public class delete_atanyindex{
    public static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
        }
    }
    public static class list{
        Node deleteAtIndex(Node head, int idx){
            if (head == null) {
                System.out.println("List is empty");
                return null;
            }

            // case 1: delete at start
            if (idx == 0) {
                System.out.println("Deleted: " + head.data);
                head = head.next;
                if (head != null) {
                    head.prev = null;
                }
                return head;
            }

            Node temp = head;
            int count = 0;

            // move to the given index
            while (temp != null && count < idx) {
                temp = temp.next;
                count++;
            }

            // if index is invalid
            if (temp == null) {
                System.out.println("Index out of range!");
                return head;
            }

            // delete the node at 'idx'
            System.out.println("Deleted: " + temp.data);

            if (temp.prev != null) {
                temp.prev.next = temp.next;
            }
            if (temp.next != null) {
                temp.next.prev = temp.prev;
            }

            return head;
        }
         void display(Node head){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data +" <-> ");
                temp=temp.next;
            }
            System.out.println("NULL");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        list DLL = new list();
        Node head=null;
        Node tail=null;

        System.out.print("enter the length of list :");
        int n = sc.nextInt();

        System.out.println("enter the element of list : ");
        for(int i=0;i<n;i++){
            System.out.print("index "+ i +" : ");
            int value = sc.nextInt();
            Node P = new Node(value);    //  here p is a new NOde:

            if(head==null){
                head=tail=P;
            }
            else{
                tail.next=P;
                P.prev=tail;
                tail=P;
            }
        }
        System.out.println("list are : ");
        DLL.display(head);

        System.out.print("enter the index after which you want to delete :");
        int idx=sc.nextInt();

        head=DLL.deleteAtIndex(head, idx);

        System.out.println("list after delection : ");
        DLL.display(head);
    }
}