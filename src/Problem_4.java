import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Problem_4 {
    static void main(String[] args){

        // Declaring a hashmap
        HashMap<Integer, Integer> map = new HashMap<>();
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number");

        // Taking input from user
        int n = scan.nextInt();

        // Declaring and initializing array arr of size n
        int arr[] = new int[n];
        System.out.println("Enter series of number");

        // Taking array input from user
        for(int i=0; i<n; i++){
            arr[i] = scan.nextInt();
        }

        // Puting 1 to 9 keys to map with default value
        for(int i=1; i<=9; i++){
            if(i==1){
                map.put(i, n);
                continue;
            }
            map.put(i, 0);
        }

        // Perform operation for calculation of multiples
        for(int num: arr){
            for(int key=2;key<=9; key++){
                if(num % key==0){
                    map.put(key, map.get(key) + 1);
                }
            }
        }

        // Printing hashmap
        System.out.println(map);

    }
}
