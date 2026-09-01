public class Array_implimentation_Using_CQueue{
    public static class CQueueArray{
        int f = -1;   // f -> front
        int r = -1;   //  r -> rear
        int size = 0;
        int[] arr = new int[7];

        public void add(int x){
            if ((r + 1) % arr.length == f) {   // condition if Queue is full
                System.out.println("Queue is FULL!");
                return;
            }
            if (size == 0) { // first element
                f = r = 0;
                arr[r] = x;
            } else {
                r = (r + 1) % arr.length;
                arr[r] = x;
            }
            size++;
        }

        public int remove(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            else if(f==arr.length-1){
                int value = arr[f];
                f=0;
                size--;
                return value;
            }
            else{
                int value = arr[f];
                f=f+1;
                size--;
                return value;
            }
        }

        public void display(){
                if(size==0){
                    System.out.println("Queue is empty ");
                    return;
                }
                else if (f<=r) {
                    for(int i=f;i<=r;i++){
                        System.out.print(arr[i]+" ");
                    }
                }
                else {
                    for(int i=f;i<arr.length;i++){
                        System.out.print(arr[i]+" ");
                    }
                    for(int i=0;i<=r;i++){
                        System.out.print(arr[i] +" ");
                    }
                }
                System.out.println();
            }

        public int peek(){
            if(size==0){
                System.out.println("Queue is empty!");
                return -1;
            }
            else return arr[f];
        }
    }
    public static void main(String[] args) {
        CQueueArray q = new CQueueArray();
        q.display();
        q.add(9);
        q.add(8);
        q.add(7);
        q.add(6);
        q.add(5);
        q.add(4);
        q.add(3);
        System.out.print("Queue is : ");
        q.display();
        System.out.println("removed element : "+ q.remove());
        System.out.println("removed element : "+ q.remove());
        System.out.println("removed element : "+ q.remove());
        System.out.println("Peeked element : " + q.peek());
        System.out.print("Queue is : ");
        q.display();     // 6 5 4 3
        System.out.println("size is : " + q.size);
        q.add(99);
        System.out.print("Queue is : ");
        q.display();     //   6 5 4 3 99
          // but in Array it store like this  -> 99 8 7 6 5 4 3
          // here 8 and 7 also apper beacuse because earlier removed values 8 and 7 are 
          //still sitting in array slots — they are ignored logically by front/rear tracking.
          System.out.print("Actual element stored in array like this -> ");
          for(int i=0;i<q.arr.length;i++){
            System.out.print(+q.arr[i]+" ");
          }
        
    }
}