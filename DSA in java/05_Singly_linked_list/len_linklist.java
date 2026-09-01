// wap to count the length of linked list://

public class len_linklist{
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static int length(Node head){
        int count=0;
        while(head!=null){
            //System.out.print(count);
            count++;
            head=head.next;
        }
        return count;
    }

    public static void main(String[] args){
        Node a=new Node(3);
        Node b=new Node(5);
        Node c=new Node(90);
        Node d=new Node(48);

        a.next=b;
        b.next=c;
        c.next=d;
        System.out.println("length of linked list "+length(a));
        //length(a);
    }
}