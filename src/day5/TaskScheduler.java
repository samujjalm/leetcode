package day5;

public class TaskScheduler {
    public static int leastInterval(char[] tasks, int n) {
        int[] counts = new int[26];
        int maxFreq = 0;
        for (char task : tasks) {
            counts[task - 'A']++;
            maxFreq = Math.max(maxFreq, counts[task - 'A']);
        }

        // How many distinct tasks tie for that maximum frequency.
        int tiedAtMax = 0;
        for (int count : counts) {
            if (count == maxFreq) {
                tiedAtMax++;
            }
        }

        // The most frequent task forces (maxFreq - 1) full gaps of length (n + 1),
        // plus a final slot for each task tied at the maximum. But if there are
        // enough distinct tasks to fill every idle slot, no idling happens at all
        // and the answer is simply the number of tasks.
        int framework = (maxFreq - 1) * (n + 1) + tiedAtMax;
        return Math.max(tasks.length, framework);
    }
}
