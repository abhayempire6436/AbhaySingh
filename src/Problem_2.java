import java.util.Scanner;

public class Problem_2 {
    static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Entet a number: ");

        // Taking input from user
        int num = scan.nextInt();

        // initializing variable j for series
        int j=1;
        for(int i=0 ; i<num; i++){

            // Printing series
            System.out.print(j+" ");
            j += 2;
        }
    }
}
