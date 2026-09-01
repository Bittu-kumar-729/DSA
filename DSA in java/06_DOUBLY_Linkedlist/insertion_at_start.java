public class insertion_at_start{
    public static class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data = data;
        }
    }

    public static class DoublyLinkedlist{
        // display list;
        void display(Node head){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" <-> ");
                temp=temp.next;
            }
            System.out.println("NULL");
        }
        // insert at start and return new head : 
        Node insertAtStart(Node head , int x){
            Node newNode = new Node(x);
            newNode.next=head;
            if(head!=null){
                head.prev=newNode;
            }
            head=newNode;
            return head;
        }
    }
    public static void main(String[] args) {
        DoublyLinkedlist DLL=new DoublyLinkedlist();

        // Node creation :
        Node a = new Node(23);
        Node b = new Node(34);
        Node c = new Node(11);
        Node d = new Node(49);

        //linking of node : 
        a.prev=null;
        a.next=b;
        b.prev=a;
        b.next=c;
        c.prev=b;
        c.next=d;
        d.prev=c;
        d.next=null;

        System.out.println("Doubly linkedlist are : ");
        DLL.display(a);
        System.out.println("list After insertion at start : ");
        Node newhead = DLL.insertAtStart(a, 99);
        DLL.display(newhead);
    }
}