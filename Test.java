package Study.Task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class Test {

    public static void main(String[] args) {
        
        Map <String, Integer> scoresOfStudent = new HashMap<>();
        List<String> names = new ArrayList<>();
        Set<Integer> scores = new HashSet<>();

        scoresOfStudent.put("Abu Bakr", 82);
        scoresOfStudent.put("Umar", 95);
        scoresOfStudent.put("Uthman", 90);
        scoresOfStudent.put("Ali", 82);

        
        Map.Entry<String, Integer> maxEntry = null;

        for (Map.Entry<String, Integer> entry : scoresOfStudent.entrySet()) {


            if (maxEntry == null || entry.getValue() > maxEntry.getValue()) {
                
                maxEntry = entry;
                
            }
            
            System.out.println(entry.getKey() + " scored: " + entry.getValue());
            
            names.add(entry.getKey());
            scores.add(entry.getValue());
            
        }
        
        System.out.println('\n' + maxEntry.getKey() + " got the highest score, the score was: " + maxEntry.getValue());
        
        Collections.sort(names);

        System.out.println("\nStudent name in the alphabet orders: ");

        for (String name : names) {
            
            System.out.println(name);

        }

        System.out.println("\nStudent score: ");

        for (Integer score : scores) {

            System.out.println(score);

        }

    }
    
}
