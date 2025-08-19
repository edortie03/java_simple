public class BinarySachi {
    public static int bin(int[] x, int y) {
        int l = 0;
        int h = x.length - 1;
    while (l <= h) {
        int mid = (l + h) / 2;
        if (x[mid] == y){
            return mid;
        } else if (x[mid] < y) {
            l = mid + 1;
        } else {
            h = mid - 1;
        }
    }
    return -1;
    }
    public static void main(String[] args) {
        int[] x = {1,2,3,4,5,7,9,10,23,26,67,78,98};
        int y = 78; 
        int r = bin(x, y);

        if (r != -1) {
            System.out.println("Element " + y + " is at the index of: " + r);
        } else {
            System.out.println("null");
        }
    }
}