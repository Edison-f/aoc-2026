import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class d5p1 {

    static HashMap<Long, HashMap<Long, HashSet<Integer>>> map = new HashMap<>();
    static String[] input;

    public static void recursive(int x, long n, long k) {
        map.putIfAbsent(n, new HashMap<>());
        map.get(n).putIfAbsent(k, new HashSet<>());
        if (!map.get(n).get(k).add(x) || x >= input.length || k == 0) {
            return;
        }
        recursive(x + 1, n, k);
        String s = Long.toString(n);
        long next = n;
        String s1 = input[x];
        if (s1.equals("[oct]")) {
            next = Long.parseLong(Long.toOctalString(n));
        } else if (s1.equals("[bksp]")) {
            next = s.length() == 1 ? 0 : Long.parseLong(s.substring(0, s.length() - 1));
        } else if (s1.charAt(1) == '*') {
            next *= Long.parseLong(s1.substring(2, 3));
        } else if (s1.charAt(1) == '/') {
            next /= Long.parseLong(s1.substring(2, 3));
        } else if (s1.length() == 3) { // just num
            next = (next * 10) + Long.parseLong(s1.substring(1, 2));
        } else { // a -> b
            next = Long.parseLong(s.replaceAll(s1.charAt(1) + "", s1.charAt(4) + ""));
        }
        recursive(0, next, k - 1);
    }


    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day5.txt");
        Scanner in = new Scanner(fs);
        input = in.nextLine().split(" ");
        recursive(0, 0, 3);
        long result = 0;
        for(long l : map.keySet()) {
//            System.out.println(l);
            result += l;
        }
        System.out.println(result);
    }
}
