package Arrays;

public class CountInversions {
    public int[] findTwoElement(int[] arr) {
        long n = arr.length;

        long sum = n * (n + 1) / 2;
        long squareSum = n * (n + 1) * (2 * n + 1) / 6;

        long actualSum = 0;
        long actualSquareSum = 0;

        for (int num : arr) {
            actualSum += num;
            actualSquareSum += (long) num * num;
        }

        long d = actualSum - sum;
        long s = (actualSquareSum - squareSum) / d;

        long repeating = (d + s) / 2;
        long missing = (s - d) / 2;

        return new int[]{(int) repeating, (int) missing};
    }

}
