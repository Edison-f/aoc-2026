import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.*;

public class d5p2 {
    static HashMap<Long, HashSet<Integer>> map = new HashMap<>();
    static String[] input;

    public static void recursive(int x, long n) {
        map.putIfAbsent(n, new HashSet<>());
        if (!map.get(n).add(x) || x >= input.length || n > 9999) {
            return;
        }
        System.out.println(n);
        recursive(x + 1, n);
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
        recursive(0, next);
    }

    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day5.txt");
        Scanner in = new Scanner(fs);

        input = in.nextLine().split(" ");
        long result = 0;
        HashSet<Integer> set = new HashSet<>();
        HashSet<Integer> exhaust = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();
        queue.add(0);
        while (!queue.isEmpty()) {
            for (int i = queue.size(); i > 0; i--) {
                int curr = queue.poll();
                if (!exhaust.add(curr) || curr > 9999) {
                    continue;
                }
                String s = Integer.toString(curr);
                for (int x = 0; x < input.length; x++) {
                    int next = curr;
                    String s1 = input[x];
                    if (s1.equals("[oct]")) {
                        long l = Long.parseLong(Long.toOctalString(curr));
                        if(l > 9999) {
                            next = 0;
                        } else {
                            next = (int) l;
                        }
                    } else if (s1.equals("[bksp]")) {
                        next = s.length() == 1 ? 0 : Integer.parseInt(s.substring(0, s.length() - 1));
                    } else if (s1.charAt(1) == '*') {
                        next *= Integer.parseInt(s1.substring(2, 3));
                    } else if (s1.charAt(1) == '/') {
                        next /= Integer.parseInt(s1.substring(2, 3));
                    } else if (s1.length() == 3) { // just num
                        next = (next * 10) + Integer.parseInt(s1.substring(1, 2));
                    } else { // a -> b
                        next = Integer.parseInt(s.replaceAll(s1.charAt(1) + "", s1.charAt(4) + ""));
                    }
                    if (next < 10000 && set.add(next)) {
                        queue.add(next);
                    }
                }
                exhaust.add(curr);
            }
        }
        for(int i : set) {
            System.out.println(i);
            result += i;
        }
        System.out.println(result);
    }
}
