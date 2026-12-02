import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class PartTwo {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("input.txt");
        String content = Files.readString(input);
        char previousChar = 'r';
        long totalDeplacement = 0;
        String pattern = "roygbv";
        char[] contentArray = content.toCharArray();
        Arrays.sort(contentArray);
        List<Character> contentList = new ArrayList<>();
        contentList = new ArrayList<>();
        for (char c : contentArray) {
            contentList.add(c);
        }

        contentList.remove(Character.valueOf('\n'));


        HashMap<Character, Integer> count = new HashMap<>();
        for (char c : contentList) {
            count.put(c, count.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < contentList.size(); i++) {
            int previousInstru = pattern.indexOf(previousChar);
            int maxDistance = 0;
            char maxChar = ' ';
            for (char c : count.keySet()) {
                int currentInstru = pattern.indexOf(c);
                int distance = currentInstru - previousInstru;
                if (distance <= 0) {
                    distance += 6;
                }
                if ((distance > maxDistance || maxChar == ' ') && count.get(c) > 0) {
                    maxDistance = distance;
                    maxChar = c;
                }
            }
            count.put(maxChar, count.get(maxChar) - 1);
            totalDeplacement += maxDistance;
            previousChar = maxChar;
        }
        System.out.println(totalDeplacement);
    }
}