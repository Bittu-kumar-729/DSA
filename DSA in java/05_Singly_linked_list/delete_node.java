
// wap to delete (at start,end,mid) a node from a linked list

public  class delete_node{
    public static class  Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }

    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;

        void insertAtEnd(int data){
            Node temp=new Node(data);
            if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
        }
        void deleteNode(int idx){
            // case: delete head
            if(idx==0){
                head=head.next;
                if(head==null){  //list become empty
                    tail=null;
                }
                return;
            }

            Node temp=head;
            for(int i=1;i<=idx-1;i++){
                temp =temp.next;
            }
            //deleting middle node:
            temp.next=temp.next.next;

            // deleting last node:
            if(temp.next == null){
                tail = temp;
            }
            
        }
        void display(){
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+" ->");
                temp=temp.next;
            }
            System.out.print("NULL");
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        linkedlist ll=new linkedlist();
        ll.insertAtEnd(10);
        ll.insertAtEnd(20);
        ll.insertAtEnd(30);
        ll.insertAtEnd(40);
        ll.insertAtEnd(50);
        ll.insertAtEnd(60);
        ll.display();
        ll.deleteNode(5);
        ll.display();
        ll.deleteNode(2);
        ll.display();
        ll.insertAtEnd(88);
        ll.display();
    }
}