package easy;

import java.util.HashMap;

public class HasGroupsSizeX {
    public static void main(String[] args) {
        int[] deck = new int[]{1, 2, 3, 4, 4, 3, 2, 1};
//        int[] deck = new int[]{1, 1, 1, 2, 2, 2, 3, 3};

        System.out.println(hasGroupsSizeX(deck));
    }

    static boolean hasGroupsSizeX(int[] deck) {
        HashMap<Integer, Integer> partitions = new HashMap<>();

        for (int j : deck) {
            if (partitions.containsKey(j)) {
                partitions.put(j, partitions.get(j) + 1);
            } else {
                partitions.put(j, 1);
            }
        }

        int gcd = 0;

        for (int counts: partitions.values()) {
            gcd = findGcd(gcd, counts);
            if (gcd == 1) {
                return false;
            }
        }

        return gcd > 1;
    }

    static int findGcd(int a, int b) {
        while (b!=0) {
            int reminder = a % b;
            a = b;
            b = reminder;
        }

        return a;
    }
}
