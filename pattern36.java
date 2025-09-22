import java.util.Scanner;

public class pattern36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:- ");
        int n = sc.nextInt();
        int[][] a = new int[n][n];
        int num = 1, top=0;
        int bottom = n-1;
        int left = 0;
        int right = n-1;
        while (top<=bottom && left<= right){
            for (int i = left; i<=right; i++) a[top][i] = num++;
            top++;
            for (int i = top
            ; i<=bottom; i++) a[i][right] = num++;
            right--;
            for (int i = right; i>=left; i--) a[bottom][i] = num++;
            bottom--;
            for (int i = bottom; i>=top; i--) a[i][left] = num++;
            left++;
        }
        for (int[] row : a){
            for (int val : row){
                System.out.printf("%-3d",val);
            }
            System.out.println();
        }
    }
}
