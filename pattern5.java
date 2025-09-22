import java.util.Scanner;

public class pattern5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number:- ");
        int num = sc.nextInt();
        for (int i = 1; i<=num; i++){
            for (int j = i; j<num; j++){
                System.out.print(" ");
            }
            for (int k = 1; k<=(2*i-1); k++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("LEARNWITHREHAN");

        for (int i = num; i>=1; i--){
            for (int j=i; j<num; j++){
                System.out.print(" ");
            }
            for (int k = 1; k<=(2*i-1); k++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
