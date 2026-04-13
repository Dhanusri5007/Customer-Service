import java.util.*;

class CircularQueue {
    int size, front, rear;
    String queue[];

    CircularQueue(int size) {
        this.size = size;
        queue = new String[size];
        front = -1;
        rear = -1;
    }

    void enqueue(String data) {
        if ((rear + 1) % size == front) {
            System.out.println("Queue is FULL!");
            return;
        }

        if (front == -1) {
            front = 0;
        }

        rear = (rear + 1) % size;
        queue[rear] = data;
        System.out.println(data + " added");
    }

    void dequeue() {
        if (front == -1) {
            System.out.println("Queue is EMPTY!");
            return;
        }

        System.out.println("Served: " + queue[front]);

        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    void display() {
        if (front == -1) {
            System.out.println("Queue is EMPTY!");
            return;
        }

        System.out.print("Queue: ");
        int i = front;
        while (true) {
            System.out.print(queue[i] + " ");
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println();
    }
}

public class CustomerService {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CircularQueue cq = new CircularQueue(5);

        while (true) {
            System.out.println("\n1. Add Customer");
            System.out.println("2. Serve Customer");
            System.out.println("3. Display Queue");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter customer name: ");
                    String name = sc.nextLine();
                    cq.enqueue(name);
                    break;

                case 2:
                    cq.dequeue();
                    break;

                case 3:
                    cq.display();
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}