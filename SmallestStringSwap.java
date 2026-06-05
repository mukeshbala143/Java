import java.util.Scanner;

public class SmallestStringSwap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the string (lowercase english letters):");
        String s = sc.nextLine();
        
        char[] arr = s.toCharArray();
        int[] lastOccurrence = new int[26];
        
        for (int i = 0; i < arr.length; i++) {
            lastOccurrence[arr[i] - 'a'] = i;
        }
        
        for (int i = 0; i < arr.length; i++) {
            boolean swapped = false;
            
            for (int d = 0; d < arr[i] - 'a'; d++) {
                if (lastOccurrence[d] > i) {
                    char temp = arr[i];
                    arr[i] = arr[lastOccurrence[d]];
                    arr[lastOccurrence[d]] = temp;
                    swapped = true;
                    break;
                }
            }
            
            if (swapped) {
                break;
            }
        }
        
        System.out.println("Lexicographically smallest string after one swap:");
        System.out.println(new String(arr));
        
        sc.close();
    }
}