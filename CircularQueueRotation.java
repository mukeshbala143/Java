import java.util.Scanner;

public class CircularQueueRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter N:");
        int n = sc.nextInt();

        int[] queue = new int[n];
        System.out.println("Enter the queue elements:");
        for (int i = 0; i < n; i++) {
            queue[i] = sc.nextInt();
        }

        System.out.println("Enter target X:");
        int target = sc.nextInt();

        int targetIndex = 0;
        for (int i = 0; i < n; i++) {
            if (queue[i] == target) {
                targetIndex = i;
                break; 
            }
        }

        int frontToRearMoves = targetIndex; 
        int rearToFrontMoves = n - targetIndex; 

        int minOperations = Math.min(frontToRearMoves, rearToFrontMoves);

        System.out.println("Minimum operations required: " + minOperations);

        sc.close();
    }
}