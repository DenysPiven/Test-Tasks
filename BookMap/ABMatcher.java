import java.io.*;
import java.util.*;

public class ABMatcher {
    public static void main(String[] args) {
        try {
            File inputFile = new File("input.txt");
            File outputFile = new File("output.txt");

            Scanner scanner = new Scanner(inputFile);
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            // Reading the first line to get n and q
            int n = scanner.nextInt();
            int q = scanner.nextInt();
            scanner.nextLine();

            // Reading the string S
            String S = scanner.nextLine();

            while (q-- > 0) {
                int l = scanner.nextInt() - 1; // Convert to zero-based index
                int r = scanner.nextInt() - 1;
                int k = scanner.nextInt() - 1;

                // Validating l, r, and k
                if (l < 0 || l >= n || r < 0 || r >= n || k < 0 || k > (r - l)) {
                    writer.write("-1");
                    writer.newLine();
                    continue;
                }

                String sub = S.substring(l, r + 1);
                if (k >= sub.length()) {
                    writer.write("-1");
                    writer.newLine();
                    continue;
                }

                char target = sub.charAt(k);
                int targetCount = 0;

                // Count the occurrence of target character at k
                for (int i = 0; i <= k; i++) {
                    if (sub.charAt(i) == target) {
                        targetCount++;
                    }
                }

                char opposite = target == 'A' ? 'B' : 'A';
                int oppositeCount = 0;
                int resultIndex = -1;

                // Find the targetCount-th occurrence of opposite character
                for (int i = 0; i < sub.length(); i++) {
                    if (sub.charAt(i) == opposite) {
                        oppositeCount++;
                        if (oppositeCount == targetCount) {
                            resultIndex = i + 1; // Convert back to one-based index
                            break;
                        }
                    }
                }

                writer.write(resultIndex == -1 ? "-1" : String.valueOf(resultIndex));
                writer.newLine();
            }

            scanner.close();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
