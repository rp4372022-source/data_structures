package with_linklist;

public class Queue {
    Node front;
    Node rear;

    public void enqueue(int data) {
        Node n = new Node(data);
        if (rear == null) {
            //Node n = new Node(data);
            rear = n;
            front = n;
            return;
        }
        rear.next = n;
        rear = rear.next;
    }

    public int dequeue() {
        if (front == null) {
            throw new IllegalArgumentException("Queue is empty");
        }
        if (front == rear) {
            rear = rear.next; //null
        }
        int data = front.data;
        front = front.next;
        return data;
    }

    public void getAll() {
        if (front == null) {
            System.out.println("Queue is empty"); 
        }else {
            Node t = front;
            while (t != rear) {
                System.out.print(t.data + " -> ");
                t = t.next;
            }
            System.out.println(t.data);
        }
    }
}
