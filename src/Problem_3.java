import java.util.Scanner;

public class Problem_3 {
    static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter a number: ");

        // Taking input from user
        int n = scan.nextInt();

        // Initializing variable j for printing series
        int j=1;

        if(n%2==0)
            n -= 1;
        for(int i=0; i<n; i++){

            //Printing series
            System.out.print(j+" ");

            // Incrementing varibale j by 2
            j += 2;
        }
    }
}
