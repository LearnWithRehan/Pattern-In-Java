import java.util.Scanner;

public class pattern27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:- ");
        int n = sc.nextInt();
        for (int i = n; i>=1; i--){
            for (int j = n; j>i; j--){
                System.out.print(" ");
            }
            for (int j = 1; j<= i*2-1; j++){
                if (j ==  1 || j == i*2-1 || i == n)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
        for (int i = 2; i<=n; i++){
            for (int j = n; j>i; j--){
                System.out.print(" ");
            }
            for (int j = 1; j<=i*2-1; j++){
                if (j==1 || j == i*2-1 || i ==n)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}
