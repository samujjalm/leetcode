package day9;

public class MergeTriplets {
    public static boolean mergeTriplets(int[][] triplets, int[] target) {
        // Merging only ever takes maximums, so a triplet with ANY value exceeding
        // the target is poison — using it could never be undone. Discard those,
        // then simply check whether the survivors can supply each target position.
        boolean[] found = new boolean[3];

        for (int[] t : triplets) {
            if (t[0] > target[0] || t[1] > target[1] || t[2] > target[2]) {
                continue;
            }
            for (int i = 0; i < 3; i++) {
                if (t[i] == target[i]) {
                    found[i] = true;
                }
            }
        }
        return found[0] && found[1] && found[2];
    }
}
