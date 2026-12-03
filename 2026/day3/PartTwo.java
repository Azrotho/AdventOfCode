import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class PartTwo {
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
        for(int i = 0; i < 141; i++) {
            for(int j = 0; j < 141; j++) {
                for(int di = 0; i + di < 141; di++) {
                    for(int dj = 1; dj + j < 141; dj++) {
                        if(i + dj >= 141) continue;
                        if(j + dj >= 141) continue;
                        if(i + di + dj >= 141) continue;
                        if(j + dj - di >= 141) continue;
                        if(i + di >= 141) continue;
                        if(j - di < 0) continue;
                        if(carre[i][j] == '#' && carre[i + di][j + dj] == '#' && carre[i + dj][j - di] == '#' && carre[i + di + dj][j + dj - di] == '#') {
                            total = total + 1;
                        }
                    }
                }
            }
        }
        System.out.println(total);
    }
}