public class Lesson2Demo {
    public static void main(String[] args) {
        int[] a = {4, 7, 2};

        System.out.println(a[1]);      // 7 (indexes start at 0)
        System.out.println(a.length);  // 3

        // loop through the array
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }

        // Common error: the valid indexes are 0, 1, 2.
        // Remove the // below, run the program, and read the error message.
        // System.out.println(a[3]);
    }
}
