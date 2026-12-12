import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        String puzzleInput = Files.readString(Path.of("../input.txt"));
        // Replace these placeholders with your Part 1 and Part 2 solutions.
        System.out.println("Puzzle Input: " + puzzleInput);
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String line : puzzleInput.split("\n")) {
            frequencyMap.put(line, frequencyMap.getOrDefault(line, 0) + 1);
        }
        //top 3 with mx frequencies get them in respective variables
        List<Map.Entry<String, Integer>> top3 = frequencyMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Top 1: " + top3.get(0).getKey() + " - " + top3.get(0).getValue());
        System.out.println("Top 2: " + top3.get(1).getKey() + " - " + top3.get(1).getValue());
        System.out.println("Top 3: " + top3.get(2).getKey() + " - " + top3.get(2).getValue());

        // lowest 3 with min frequencies get them in respective variables
        List<Map.Entry<String, Integer>> bottom3 = frequencyMap.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue())
                .limit(3)
                .collect(Collectors.toList());  

        System.out.println("Bottom 1: " + bottom3.get(0).getKey() + " - " + bottom3.get(0).getValue());
        System.out.println("Bottom 2: " + bottom3.get(1).getKey() + " - " + bottom3.get(1).getValue());
        System.out.println("Bottom 3: " + bottom3.get(2).getKey() + " - " + bottom3.get(2).getValue());

        System.out.println("Part 1: " + "Multiply the top 3 frequencies keys: " + Integer.parseInt(top3.get(0).getKey()) * Integer.parseInt(top3.get(1).getKey()) * Integer.parseInt(top3.get(2).getKey()));
        System.out.println("Part 2: " + "Multiply the bottom 3 frequencies keys: " + Integer.parseInt(bottom3.get(0).getKey()) * Integer.parseInt(bottom3.get(1).getKey()) * Integer.parseInt(bottom3.get(2).getKey()));
    }
}
