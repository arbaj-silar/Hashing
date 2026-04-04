import java.util.HashSet;

import javax.swing.text.html.HTMLDocument.Iterator;

public class HashSets {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(4);
        set.add(2);
        set.add(9);
        set.add(2);

        System.out.println("Size: " + set.size());
        System.out.println(set);
        set.forEach(n -> System.out.println(n));
        
        Iterator it = (Iterator) set.iterator();
        if(set.contains(2)) {
            System.out.println("It contains");
        }

        set.remove(9);
        if(!set.contains(9)) {
            System.out.println("Doesn't contains");
        }
    }
}
