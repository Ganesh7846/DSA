class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}
class llop{
    public static Node head;

    public static void addAtFront(int data) {
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;

    }

    public static void addAtLast(int data) {
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node curr = head;

        while(curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }

    public static void printList(){
        if(head == null){
            System.out.println("List is Empty");
            return;
        }
        Node curr = head;
        while(curr != null){
            System.out.print(+curr.data+" -> ");
            curr = curr.next;
        }
        System.out.print("null");
    }

    public static void deleteAtFirst(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        head = head.next;
        
    }

    public static void deleteAtLast(){
        if(head == null){
            System.out.println("List is empty");
            return;
        }
        Node curr = head;
        while(curr.next.next != null){
            curr = curr.next;
        }
        curr.next = null;
    }

    public static int SearchItratively(int tar){
        Node curr = head;
        int i =1;
        while(curr != null){
            if(curr.data == tar){
                return i;
            }
            curr = curr.next;
            i++;
        }
        return -1;
    }

    public static int heplper(Node head , int key) {
        if(head == null){
            return -1;
        }
        if(head.data == key) {
            return 0;
        }

        int idx = heplper(head.next, key);
        if(idx!=key){
            return -1;
        }
        return idx+1;

    }
    public static int serRec(int key){
        return heplper(head, key);
    }

    public static void reverse() {
        Node prev = null;
        Node curr = head;
        Node next;

        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public static void printHello(){
        System.out.println("Hello world");
    }

    public static String greet(String str) {
        if(str == "GoodMorning"){
            return "GoogMorning, Have a Nice Day:>";
        }
        return "Good AfterNoon,Sweet Dreams :<";
        
    }
}


public class LinkedList{
    public static void main(String[] args) {
        llop ll = new llop();
        // ll.addAtFront(1);
        
        ll.addAtFront(0);
        ll.addAtFront(1);
        ll.addAtFront(2);
        ll.addAtLast(6);
        ll.addAtLast(78);
        // ll.printList();
        ll.deleteAtFirst();
        ll.printList();
        ll.deleteAtLast();
        System.out.println();
        ll.printList();
        System.out.println();
        System.out.println(ll.SearchItratively(34));
        System.out.println(ll.serRec(34));
        ll.reverse();
        ll.printList();

    }
}
