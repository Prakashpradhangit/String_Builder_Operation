import java.util.HashMap;
import java.util.Map;

public class FrequencyCounter {

    public static <T> Map<T, Integer> countFrequency(T[] array) {

        Map<T, Integer> frequencyMap = new HashMap<>();

        for (T element : array) {

            frequencyMap.put(
                element,
                frequencyMap.getOrDefault(element, 0) + 1
            );

        }

        return frequencyMap;
    }
    public static void main(String[] args) {

        Integer [] arr = {1,5,4,5,5,5,5,7,8,9,10,11,15,15};

        Map<Integer, Integer> result = countFrequency(arr);

        System.out.println(result);

    }
}