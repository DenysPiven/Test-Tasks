import java.io.*;

public class ABMatcher {
    public static void main(String[] args) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader("input.txt"));
            BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"));

            String[] firstLine = reader.readLine().split(" ");
            int n = Integer.parseInt(firstLine[0]);
            int q = Integer.parseInt(firstLine[1]);

            String S = reader.readLine();

            int[] prefixA = new int[n + 1];
            int[] prefixB = new int[n + 1];

            for (int i = 0; i < n; i++) {
                prefixA[i + 1] = prefixA[i] + (S.charAt(i) == 'A' ? 1 : 0);
                prefixB[i + 1] = prefixB[i] + (S.charAt(i) == 'B' ? 1 : 0);
            }

            for (int i = 0; i < q; i++) {
                String[] query = reader.readLine().split(" ");
                int l = Integer.parseInt(query[0]) - 1;
                int r = Integer.parseInt(query[1]) - 1;
                int k = Integer.parseInt(query[2]) - 1;

                if (l < 0 || l >= n || r < 0 || r >= n || k < 0 || k > (r - l)) {
                    writer.write("-1\n");
                    continue;
                }

                int targetPos = l + k;
                char targetChar = S.charAt(targetPos);
                int[] prefixTarget = targetChar == 'A' ? prefixA : prefixB;
                int[] prefixOpposite = targetChar == 'A' ? prefixB : prefixA;

                int targetCount = prefixTarget[targetPos + 1] - prefixTarget[l];

                int resultIndex = -1;
                for (int j = l; j <= r; j++) {
                    if (prefixOpposite[j + 1] - prefixOpposite[l] == targetCount) {
                        resultIndex = j - l + 1;  // Relative to the substring
                        break;
                    }
                }

                writer.write(resultIndex == -1 ? "-1\n" : resultIndex + "\n");
            }

            reader.close();
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
