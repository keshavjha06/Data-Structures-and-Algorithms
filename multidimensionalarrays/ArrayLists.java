package multidimensionalarrays;

import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(3);
        a.add(12);
        a.add(33);
        ArrayList<Integer> b = new ArrayList<>();
        b.add(14);
        b.add(55);
        b.add(69);
        ArrayList<Integer> c = new ArrayList<>();
        c.add(71);
        c.add(83);
        c.add(99);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(a);
        arr.add(b);
        arr.add(c);
        // System.out.println(arr);

        /* for (int i = 0; i < arr.size(); i++) {
            for (int j = 0; j < arr.get(i).size(); j++) {
                System.out.print(arr.get(i).get(j) + " ");
            }
            System.out.println();
        } */

        arr.add(new ArrayList<>());
        arr.get(arr.size() - 1).add(100);
        arr.get(arr.size() - 1).add(200);
        for (ArrayList<Integer> list : arr) {
            for (Integer ele : list) {
                System.out.print(ele + " ");
            }
            System.out.println();
        }

    }
}
