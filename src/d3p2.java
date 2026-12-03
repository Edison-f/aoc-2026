import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class d3p2 {
    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day3.txt");
        Scanner in = new Scanner(fs);
        ArrayList<String> temp = new ArrayList<>();
        while(in.hasNextLine()) {
            temp.add(in.nextLine());
        }
        int n = temp.size();
        int m = temp.getFirst().length();
        char[][] grid = new char[n][m];
        for(int i = 0; i < n; i++) {
            grid[i] = temp.get(i).toCharArray();
        }
        int result = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                for(int len = 1; i + len < n && j + len < m; len++) {
                    for (int rot = 0; rot < len; rot++) { // we love for loops!
                        if(grid[i][j + rot] == '#' && grid[i + len - rot][j]  == '#' && grid[i + rot][j + len]  == '#' && grid[i + len][j + len - rot] == '#') {
                            result++;
                        }
                    }

                }
            }
        }
        System.out.println(result);
    }
}
