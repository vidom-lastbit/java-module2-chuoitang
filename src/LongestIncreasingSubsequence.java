import java.util.Scanner;
import java.util.Arrays;

public class LongestIncreasingSubsequence {

    public static String findLIS(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }

        char[] chars = str.toCharArray();
        int n = chars.length;

        int[] dp = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);

        int maxLength = 1;
        int maxIndex = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (chars[i] > chars[j] && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
            if (maxLength < dp[i]) {
                maxLength = dp[i];
                maxIndex = i;
            }
        }

        StringBuilder sb = new StringBuilder();
        int k = maxIndex;
        while (k != -1) {
            sb.append(chars[k]);
            k = prev[k];
        }

        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        String lis = findLIS(input);
        
        System.out.println(lis);
    }
}