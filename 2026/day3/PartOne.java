import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

class PartOne {
    public static void main(String[] args) throws IOException {
        Path input = Path.of("input.txt");
        String content = Files.readString(input);
        char[][] carre = new char[141][141];
        int counter = 0;
        int total = 0;

        // Lecture file
        for (String line : content.split("\n")) {
            char[] lineA = line.toCharArray();
            for(int i = 0; i < lineA.length; i++) {
                carre[counter][i] = lineA[i];
            }
            counter = counter + 1;
        }

        for(int radius = 1; radius < 141; radius++) {
            for(int i = 0; i < (141 - radius); i++) {
                for(int j = 0; j < (141 - radius); j++) {
                    if(carre[i][j] == '#' && carre[i+radius][j] == '#' && carre[i][j+radius] == '#' && carre[i+radius][j+radius] == '#') {
                        total = total + 1;
                    }
                }
            }
        }

        System.out.println(total);
    }
}