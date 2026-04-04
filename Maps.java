import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        map.put("India", 140);
        map.put("USA", 33);
        map.put("China", 150);

        map.forEach((s, i) -> System.out.println(s +" : "+i));

        if(map.containsKey("India")) {
            System.out.println("True");
        }
    }
}