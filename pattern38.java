import java.util.Scanner;

public class pattern38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of rows:");
        int num = sc.nextInt();
        for (int i = 1; i<=num; i++){
            for (int j =1; j<=num; j++){
               // System.out.print("* ");
                if ((i+j)%2==0){
                    System.out.print("* "); //after star one space
                }else {
                    System.out.print("  "); //2 space
                }
            }
            System.out.println();
        }
    }
}
