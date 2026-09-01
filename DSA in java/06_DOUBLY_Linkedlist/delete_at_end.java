
import java.util.Scanner;

public class delete_at_end{
    public static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    public static class list{

        Node deleteAtEnd(Node head){
            //  if list is empty:
            if(head==null){
                System.out.println("list is empty , nothing to delete");
                return null;
            }
            // if only one node is present:
            if(head.next==null){
                return null;
            }
            Node temp=head; 
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.prev.next=null;
            return head;
        }
        Node deleteAtStart(Node head){
            // if list is empty:
            if(head==null){
                System.out.println("List is empty Nothing to be deleted :");
                return null;
            }
            // if onliy one node present:
            if(head.next==null){
                return null;
            }
            head=head.next;
            head.prev=null;
            return head;
        }
        // disply the list: 
        void display(Node head){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data + " <-> ");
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

        head=DLL.deleteAtEnd(head);
        System.out.println("After delection at end list are :");
        DLL.display(head);

        
        head=DLL.deleteAtStart(head);
        System.out.println("After delection from start list is : ");
        DLL.display(head);
    }
}