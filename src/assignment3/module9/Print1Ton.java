package assignment3.module9;


    import java.util.Scanner;

public class Print1Ton {

        // Recursive method
        static void printNumbers(int n) {
            if (n == 0) {
                return; // base case
            }

            printNumbers(n - 1); // recursive call
            System.out.print(n + " ");
        }

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter value of n: ");
            int n = sc.nextInt();

            printNumbers(n);

            sc.close();
        }
    }

