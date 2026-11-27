public class task7 {
    public static void main(String[] args) {
        int[] a = {3, 8, 5, 2, 7, 4, 9, 6};
        int[] b = new int[a.length];
        int n = 0;

        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                b[n] = a[i];
                n++;
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(b[i] + " ");
        }
    }
}