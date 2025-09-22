import java.util.Scanner;

public class pattern16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number:- ");
        int num = sc.nextInt();

        for (int i =1; i<=num; i++){
            for (int j=i; j<num; j++){
                System.out.print(" ");
            }
            for (int k =1; k<=i; k++){
                System.out.print(k);
            }
            for (int k = i-1; k>=1; k--){
                System.out.print(k);
            }
            System.out.println();
        }
    }

}
