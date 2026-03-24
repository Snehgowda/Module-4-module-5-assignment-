package module10;

public class CountNodes {
        static int count(Node head) {
            int c = 0;
            while (head != null) {
                c++;
                head = head.next;
            }
            return c;
        }
    }

