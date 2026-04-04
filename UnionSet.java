import java.util.HashSet;

public class UnionSet {

    public static int union(int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<Math.max(arr1.length, arr2.length); i++) {
            if(i<arr1.length) {
                set.add(arr1[i]);
            } 
            set.add(arr2[i]);
        }

        return set.size();
    }
    public static void main(String[] args) {
        int arr1[] = {1, 2, 4, 5, 9};
        int arr2[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println(union(arr1, arr2));
    }
}
