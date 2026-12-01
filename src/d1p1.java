import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Scanner;

public class d1p1 {
    public static void main(String[] args) throws FileNotFoundException {
        FileInputStream fs = new FileInputStream("./inputs/day1.txt");
        Scanner in = new Scanner(fs);
        HashMap<Long, Integer> map = new HashMap<>();
        while(in.hasNextLine()) {
            long key = Long.parseLong(in.nextLine());
            map.put(key, map.getOrDefault(key, 0) + 1);
        }
        PriorityQueue<Long> queue = new PriorityQueue<>((o1, o2) -> map.get(o2) - map.get(o1));
        for(long k : map.keySet()) {
            queue.add(k);
        }
        int n = 3;
        long result = 1;
        while(n-- > 0) {
            result *= queue.poll();
        }
        System.out.println(result);
    }
}
