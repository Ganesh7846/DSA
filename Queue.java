public class Queue {
    static int capacity = 5;
    static int arr[] = new int[capacity];
    static int rear = 0;
    static int front = 0;

    public static void enQueue(int data){
        if(rear == front){
            System.out.println("Queue is Empty:<");
        }
        arr[rear] = data;
        rear++;
    }

    public static int deQueue(){
        if(rear == front){
            return -1;
        }
        int res = arr[front];
        for(int i=1;i<arr.length;i++){
            arr[i-1] = arr[i];
            rear--;
        }
        return res;
    }
    public static void main(String[] args) {
        enQueue(2);
        enQueue(5);
        enQueue(8);

    }
}
