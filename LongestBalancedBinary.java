import java.util.HashMap;
import java.util.Scanner;

public class LongestBalancedBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter N:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter the elements (0s and 1s):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1); 
        
        int maxLength = 0; 
        int runningScore = 0; 
        
        for (int i = 0; i < n; i++) {
            if (arr[i] == 0) {
                runningScore -= 1;
            } else {
                runningScore += 1;
            }
            
            if (map.containsKey(runningScore)) {
                int previousIndex = map.get(runningScore);
                int currentLength = i - previousIndex;
                
                maxLength = Math.max(maxLength, currentLength);
            } else {
                map.put(runningScore, i);
            }
        }
        
        System.out.println("Longest balanced segment length is: " + maxLength);
        sc.close();
    }
}