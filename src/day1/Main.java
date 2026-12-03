package day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        Map<String, Integer> occurences = new HashMap<>();
        BufferedReader br = new BufferedReader(new FileReader("src/day1/sample.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            occurences.merge(line, 1, Integer::sum);
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(occurences.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue());
        System.out.println();

        long resultMax = 1;
        for (int i = 0; i < 3; i++) {
            resultMax = resultMax * Integer.parseInt(entries.get(i).getKey());
        }

        System.out.println(resultMax);

        long resultMin = 1;
        for (int i = entries.size() - 1; i > entries.size() - 3 - 1; i--) {
            resultMin = resultMin * Integer.parseInt(entries.get(i).getKey());
        }

        System.out.println(resultMin);
    }
}