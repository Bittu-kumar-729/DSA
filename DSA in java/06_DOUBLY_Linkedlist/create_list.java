public class create_list{
    public static class Node{
        int data;
        Node next;
        Node pre;

        Node(int data){
            this.data=data;
        }
    }
    //print doubly linkedlist:
    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data +" ");
            temp=temp.next;
        }
        System.out.println("NULL");
    }

    // reverse list
    public static void displayrev(Node tail){
        Node temp=tail;
        while(temp!=null){
            System.out.print(temp.data +" ");
            temp=temp.pre;
        }
        System.out.println("NULL");
    }
    public static void displayrandom(Node random){
        Node temp=random;
        while(temp.pre!=null){
            temp=temp.pre;
        }
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        // creating Node:
        Node a = new Node(21);
        Node b = new Node(41);
        Node c = new Node(51);
        Node d = new Node(61);
        Node e = new Node(71);
        Node f = new Node(81);

        a.pre = null;
        a.next = b;
        b.pre = a;
        b.next = c;
        c.pre = b;
        c.next = d;
        d.pre = c;
        d.next = e;
        e.pre = d;
        e.next = f;
        f.pre = e;
        f.next = null;

        System.out.println("created doubly linked list are :");
        display(a);
        System.out.println("reverse doubly linkedlist are : ");
        displayrev(f);
        System.out.println("linkedlist created from node d(random Node) is :");
        displayrandom(d);
    }
}








