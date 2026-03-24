package module11;

    import java.util.Scanner;

    class Queue {
        int[] arr;
        int front, rear, max;

        Queue(int size) {
            max = size;
            arr = new int[max];
            front = 0;
            rear = -1;
        }

        void enqueue(int x) {
            if (rear == max - 1) {
                System.out.println("Queue Overflow");
            } else {
                arr[++rear] = x;
                System.out.println(x + " inserted");
            }
        }

        void dequeue() {
            if (front > rear) {
                System.out.println("Queue Underflow");
            } else {
                System.out.println(arr[front++] + " removed");
            }
        }

        void display() {
            if (front > rear) {
                System.out.println("Queue is Empty");
            } else {
                System.out.println("Queue elements:");
                for (int i = front; i <= rear; i++) {
                    System.out.println(arr[i]);
                }
            }
        }
    }

    public class QueueDemo {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            Queue q = new Queue(5);

            int choice;

            while (true) {
                System.out.println("\n1.Enqueue 2.Dequeue 3.Display 4.Exit");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        System.out.print("Enter value: ");
                        int val = sc.nextInt();
                        q.enqueue(val);
                        break;
                    case 2:
                        q.dequeue();
                        break;
                    case 3:
                        q.display();
                        break;
                    case 4:
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice");
                }
            }
        }
    }

