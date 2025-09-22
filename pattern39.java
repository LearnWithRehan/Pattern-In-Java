public class pattern39 {
    public static void main(String[] args) {
        int n = 7; // height of letters

        for (int i = 0; i < n; i++) {
            // Letter I
            if (i == 0 || i == n - 1)
                System.out.print("*****");
            else
                System.out.print("  *  ");
            System.out.print("  "); // space after I

            // Letter N
            System.out.print("*   *"); // left vertical
            System.out.print("   ");  // space before diagonal
            System.out.print("*   *"); // right vertical
            System.out.print("  ");   // space after N

            // Letter D
            if (i == 0 || i == n - 1)
                System.out.print("**** ");
            else
                System.out.print("*   * ");
            System.out.print("  ");   // space after D

            // Letter I
            if (i == 0 || i == n - 1)
                System.out.print("*****");
            else
                System.out.print("  *  ");
            System.out.print("  "); // space after I

            // Letter A
            if (i == 0)
                System.out.print("  *  "); // top of A
            else if (i == n / 2)
                System.out.print("*****"); // middle line of A
            else
                System.out.print("*   *"); // sides of A

            System.out.println(); // next row
        }
    }
}
