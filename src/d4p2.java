import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class d4p2 {
    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day4.txt");
        Scanner in = new Scanner(fs);
        StringBuilder sb = new StringBuilder();
        while(in.hasNextLine()) {
            sb.append(in.nextLine());
        }
        char[] input = sb.toString().toCharArray();
        for(int len = 1; len < input.length; len++) {
            boolean good = true;
            for(int i = 0; good && i < len; i++) {
                char base = '?';
                for(int j = 0; base == '?' && len * j + i < input.length; j++) {
                    base = input[len * j + i];
                }
                for(int j = 0; good && len * j + i < input.length; j++) {
                    good = base == input[len * j + i] || input[len * j + i] == '?';
                }
            }
            if(good) {
                System.out.println(len);
                break;
            }
        }
    }
}
