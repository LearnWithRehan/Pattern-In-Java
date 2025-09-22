import java.util.Scanner;

public class pattern35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:- ");
        int n = sc.nextInt();
        int num = 1;

        for (int i = 1; i<=n; i++){
            if (i%2 !=0){
                for (int j = 1; j<=n; j++){
                    System.out.printf("%-3d", num++);
                }
            }else {
                int temp = num + n -1;
                for (int j = 1; j<=n; j++){
                    System.out.printf("%-3d", temp--);
                }
                num += n;
            }
            System.out.println();
        }
    }
}
