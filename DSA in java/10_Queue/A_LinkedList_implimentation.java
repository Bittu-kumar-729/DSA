
public class A_LinkedList_implimentation{
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }

    }
    public static class queue{
        Node head=null;
        Node tail=null;
        int size = 0;
        public void add(int x){
            Node temp = new Node(x);
            if(head==null){
                head=tail=temp; 
            }
            else{
                tail.next=temp;
                tail=temp;
            }
            size++;
        }
        public int remove(){
            if(head==null){
                System.out.println("Queue is empty!");
                return -1;
            }
            else{
                int remove = head.data;
                head=head.next;
                size--;
                return remove;
            }
            
        }
        public int peek(){
            if(head==null){
                System.out.println("qUEUE IS empty");
                return -1;
            }
            else{
                return head.data;
            }
        }
        public void display(){
            Node temp = head;
            while(temp!=null){
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
            System.out.println(" ");
        }
        public int size(){
            return size;
        }
    }
    public static void main(String[] args) {
        queue q = new queue();

        q.add(4);
        q.add(5);
        q.add(2);
        q.add(1);
        System.out.println("Queue is :");
        q.display();
        System.out.println("size of Queue is : "+q.size()); 
        System.out.println("removed element :"+q.remove());
        System.out.println("peeked element :"+q.peek());
        System.out.println("Queue is ");
        q.display();   
        System.out.println("size of Queue is : "+q.size()); 
        q.add(999);
        System.out.println("Queue is : ");
        q.display();    
    }
}