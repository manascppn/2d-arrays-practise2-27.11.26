public class task8 {
    public static void main(String[] args) {
        int[] t = {18, 20, 22, 19, 21, 24, 16};
        int sum = 0;
        int count = 0;

        for (int i = 0; i < t.length; i++) {
            sum += t[i];
        }
        double avg = (double) sum / t.length;

        for (int i = 0; i < t.length; i++) {
            if (t[i] > avg) {
                count++;
            }
        }
        System.out.println("Average: " + avg);
        System.out.println("Days above average: " + count);
    }
}