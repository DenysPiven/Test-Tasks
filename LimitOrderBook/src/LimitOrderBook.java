import java.util.*;
import java.io.*;

public class LimitOrderBook {
    private final TreeMap<Integer, Integer> bidBook;
    private final TreeMap<Integer, Integer> askBook;

    public LimitOrderBook() {
        bidBook = new TreeMap<>(Collections.reverseOrder());
        askBook = new TreeMap<>();
    }

    public void update(int price, int size, String type) {
        var bookToUpdate = type.equals("bid") ? bidBook : askBook;
        bookToUpdate.compute(price, (key, oldValue) -> size > 0 ? size : null);
    }

    public String query(String type, Integer price) {
        switch (type) {
            case "best_bid", "best_ask" -> {
                var book = type.equals("best_bid") ? bidBook : askBook;
                var entry = book.firstEntry();
                return (entry != null) ? entry.getKey() + "," + entry.getValue() : "";
            }
            default -> {
                int bidSize = bidBook.getOrDefault(price, 0);
                int askSize = askBook.getOrDefault(price, 0);
                return Integer.toString(bidSize + askSize);
            }
        }
    }

    public void marketOrder(String type, int size) {
        var book = type.equals("buy") ? askBook : bidBook;
        while (size > 0 && !book.isEmpty()) {
            var entry = book.firstEntry();
            if (entry.getValue() <= size) {
                size -= entry.getValue();
                book.remove(entry.getKey());
            } else {
                book.put(entry.getKey(), entry.getValue() - size);
                size = 0;
            }
        }
    }

    public void processCommands() throws IOException {
        var reader = new BufferedReader(new FileReader("input.txt"));
        var writer = new PrintWriter(new FileWriter("output.txt"));
        String line;
        while ((line = reader.readLine()) != null) {
            var parts = line.split(",");
            switch (parts[0]) {
                case "u":
                    update(Integer.parseInt(parts[1]), Integer.parseInt(parts[2]), parts[3]);
                    break;
                case "q":
                    var result = query(parts[1], parts.length > 2 ? Integer.parseInt(parts[2]) : null);
                    if (!result.isEmpty()) writer.println(result);
                    break;
                case "o":
                    marketOrder(parts[1], Integer.parseInt(parts[2]));
                    break;
            }
        }
        reader.close();
        writer.close();
    }

    public static void main(String[] args) throws IOException {
        var book = new LimitOrderBook();
        book.processCommands();
    }
}
