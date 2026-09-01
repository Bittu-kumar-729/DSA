public class ArrayImplimentation{
    public static class queueA{
        int f = -1;    // f -> front:
        int r = -1;    // r -> rare:
        int size = 0;
        int[] arr = new int[100];

        public void add(int x){
            if(r==arr.length-1){
                System.out.println("Queue is full");
                return;
            }
            if(f==-1){
                f=r=0;
                arr[r]=x;
            }
            else{
               
                r++;
                 arr[r] = x;
            }
            size++;
        } 
        public int remove(){
            if(size==0){
                System.out.println("Queue is empty !");
                return -1;
            }
            f++;
            size--;
            return arr[f-1];
        }
        public int peek(){
             if(size==0){
                System.out.println("Queue is empty !");
                return -1;
            }
            return arr[f];
        }
        public void Display(){
            if(size==0){
                System.out.println("Queue is empty !");
            }
            else{
                for(int i=f;i<=r;i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println(" ");
        }
    }
    public static void main(String[] args) {
        queueA q = new queueA();
        q.Display();

        q.add(4);
        q.add(9);
        q.add(8);
        q.add(5);
        q.add(3);
        System.out.print("Queue is : " );
        q.Display();
        System.out.println("removed element : " +q.remove());
        q.Display();
        System.out.println("peeked element "+q.peek());

    }
}