public class LinearSearch {
    public static int Kevo(int[] x, int tg) {
        for (int i = 0; i < x.length; i++) {
            if (x[i] == tg) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] x = { 1, 2, 3, 5, 6, 9, 10, 12, 1345 };
        int tg = 10;
        int res = Kevo(x, tg);
        if (res == -1) {
            System.out.println("element is not found");
        } else {
            System.out.println("Element is found at index: " + res);
        }
    }
}