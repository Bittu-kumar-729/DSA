public class Linkedlist_implimentation_Using_CQueue{
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class LLCQueue{
        Node head=null;
        Node tail=null;
        int size = 0;
        public void add(int x){
            Node temp= new Node(x);
            if(head==null){
                head=tail=temp;
                tail.next=head;     // for circular link
            }
            else{
                tail.next = temp;
                tail=temp;
                temp.next = head;   // maintain circulaar link 
            }
            size++;
        }

        public int remove(){
            if(head==null){
                System.out.println("Queue is empty!");
                return -1;
            }
            int value =head.data;
            if(head==tail){
                head=tail=null;
            }
            else{
                head = head.next;
                tail.next = head;
            }
            size--;
            return value;
        }
        public int peek(){
             if(head==null){
                System.out.println("Queue is empty!");
                return -1;
            }
            else{
                return head.data;
            } 
        }

        public void display() {
            if (head == null) {
                System.out.println("Queue is empty!");
                return;
            }
    
            Node temp = head;
            do {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }while (temp != head);

            System.out.println();
        }
    }
    public static void main(String[] args) {
        LLCQueue q = new LLCQueue();

        q.display();
        q.add(99);
        q.add(88);
        q.add(77);
        q.add(66);
        q.add(55);
        System.out.print("Queue is : ");
        q.display();
        System.out.println("size is :"+ q.size);
        System.out.println("removed element : "+ q.remove());
        System.out.println("removed element : "+ q.remove());
        System.out.print("Queue is : ");
        q.display();
        System.out.println("peeked  element : "+ q.peek());
        System.out.print("Queue is : ");
        q.display();
        System.out.println("size is : "+ q.size);
        
    }
}