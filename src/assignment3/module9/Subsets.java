package assignment3.module9;

    import java.util.ArrayList;

    public class Subsets {

        // Function to generate subsets
        static void generateSubsets(int[] arr, int index, ArrayList<Integer> current) {

            if (index == arr.length) {
                System.out.println(current);
                return;
            }

            // Include current element
            current.add(arr[index]);
            generateSubsets(arr, index + 1, current);

            // Exclude current element
            current.remove(current.size() - 1);
            generateSubsets(arr, index + 1, current);
        }

        public static void main(String[] args) {

            int[] arr = {1, 2, 3};

            ArrayList<Integer> current = new ArrayList<>();

            System.out.println("All Subsets:");
            generateSubsets(arr, 0, current);
        }
    }

