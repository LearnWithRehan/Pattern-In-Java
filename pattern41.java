import java.util.Scanner;

public class pattern41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:- ");
        int n =sc.nextInt();
        for (int i = 0; i<n; i++){
            for (int j =0; j<n; j++){
                int min = Math.min(Math.min(i,j),Math.min(n-1-i,n-1-j));
                System.out.print((n-min)+" ");
            }
            System.out.println();
        }
    }
}
