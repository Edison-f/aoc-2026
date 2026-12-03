import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.*;

public class d2p2 {
    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day2.txt");
        Scanner in = new Scanner(fs);
        char[] arr = "roygbv".toCharArray();
        HashMap<Character, Integer> map = new HashMap<>();
        map.put(arr[0], 0);
        for(int i = 1; i < arr.length; i++) { // kinda just guessed from the examples
            map.put(arr[i], arr.length - i);
        }
        ArrayList<Character> input = new ArrayList<>();
        for(char c : in.nextLine().toCharArray()) {
            input.add(c);
        }
        Collections.sort(input, Comparator.comparingInt(map::get));
        int i = 0;
        long result = 0;
        for(char c : input) {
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
