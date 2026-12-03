import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class d2p1 {
    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day2.txt");
        Scanner in = new Scanner(fs);
        char[] arr = "roygbv".toCharArray();
        int i = 0;
        String input = in.nextLine();
        long result = 0;
        for(char c : input.toCharArray()) {
            i = (i + 1) % arr.length;
            result++;
            while(arr[i] != c) {
                i = (i + 1) % arr.length;
                result++;
            }
        }
        System.out.println(result);
    }
}
