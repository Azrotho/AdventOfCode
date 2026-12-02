import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

class PartOne {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("input.txt");
        String content = Files.readString(input);
        char previousChar = 'r';
        int totalDeplacement = 0;
        String pattern = "roygbv";

        for(char c : content.toCharArray()) {
            if(c == '\n') {
                System.out.println(totalDeplacement);
                return;
            }
            int currentInstu = pattern.indexOf(c);
            int previousInstu = pattern.indexOf(previousChar);
            int distance = currentInstu - previousInstu;
            if(distance <= 0) {
                distance = distance + 6;
            }
            totalDeplacement += distance;
            previousChar = c;
        }
    }
}