class Mystack {
    int [] arr;
    int Top;
    int capacity;

    Mystack(int cap){
        this.capacity = cap;
        arr = new int[cap];
        Top = -1;
}
public void push(int x){
    if(Top == capacity-1){
        System.out.println("Stack is full");
        return;
    }
    arr[++Top]=x;
}

public int pop(){
    if(Top == -1){
        System.out.println("Stack id full");
        return -1;
    }
    return arr[Top--];
}


public int peek(){
    if(Top == -1){
        System.out.println("Stack is Empty");
        return -1;
    }
    return arr[Top];
}

public boolean isEmpty(){
    return Top == -1;
}

public boolean isFull(){
    return Top == capacity-1;
}
}



public class Stack {
    public static void main(String[] args) {
        Mystack ms = new Mystack(5);
        ms.push(1);
        ms.push(2);
        ms.push(3);
        ms.push(4);
        ms.push(5);
        // ms.push(6);
        System.out.println(ms.pop());
        System.out.println(ms.pop());


    }
}
