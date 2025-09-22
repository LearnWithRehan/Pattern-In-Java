public class pattern34 {
    public static void main(String[] args) {
        String text = "LEARNWITHREHAN";
        int n = 7; // height of letters

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < text.length(); j++) {
                char ch = text.charAt(j);
                switch (ch) {
                    case 'L':
                        if (i == n - 1)
                            System.out.print("*****  ");
                        else
                            System.out.print("*      ");
                        break;
                    case 'E':
                        if (i == 0 || i == n / 2 || i == n - 1)
                            System.out.print("*****  ");
                        else
                            System.out.print("*      ");
                        break;
                    case 'A':
                        if (i == 0)
                            System.out.print("  *   ");
                        else if (i == n / 2)
                            System.out.print("*****  ");
                        else
                            System.out.print("*   *  ");
                        break;
                    case 'R':
                        if (i == 0 || i == n / 2)
                            System.out.print("****   ");
                        else if (i < n / 2)
                            System.out.print("*   *  ");
                        else
                            System.out.print("*  *   ");
                        break;
                    case 'N':
                        System.out.print("*   *  ");
                        break;
                    case 'W':
                        if (i == n - 1)
                            System.out.print("*   *   *   *  ");
                        else
                            System.out.print("*   *   *   *  ");
                        break;
                    case 'I':
                        if (i == 0 || i == n - 1)
                            System.out.print("*****  ");
                        else
                            System.out.print("  *    ");
                        break;
                    case 'T':
                        if (i == 0)
                            System.out.print("*****  ");
                        else
                            System.out.print("  *    ");
                        break;
                    case 'H':
                        if (i == n / 2)
                            System.out.print("*****  ");
                        else
                            System.out.print("*   *  ");
                        break;
                    default:
                        System.out.print("       "); // space for unknown chars
                        break;
                }
            }
            System.out.println();
        }
    }
}
