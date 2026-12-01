import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class partTwo {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("input.txt");
        String content = Files.readString(input);
        HashMap<Integer, Integer> map = new HashMap<>();

        // Lecture file
        for (String line : content.split("\n")) {
            int number = Integer.valueOf(line);
            if(map.containsKey(number)) {
                map.put(number, map.get(number) - 1);
            } else {
                map.put(number, -1);
            }
        }

        // Top 3
        int top1 = Integer.MIN_VALUE;
        int key1 = Integer.MIN_VALUE;
        int top2 = Integer.MIN_VALUE;
        int key2 = Integer.MIN_VALUE;
        int top3 = Integer.MIN_VALUE;
        int key3 = Integer.MIN_VALUE;
        for (int key : map.keySet()) {
            int value = map.get(key);
            if(value > top1) {
                top3 = top2;
                top2 = top1;
                top1 = value;
                key3 = key2;
                key2 = key1;
                key1 = key;
            } else if(value > top2) {
                top3 = top2;
                top2 = value;
                key3 = key2;
                key2 = key;
            } else if(value > top3) {
                top3 = value;
                key3 = key;
            }
        }

        System.out.println(key1 * key2 * key3);

    }
}