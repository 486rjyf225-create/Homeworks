import java.util.Arrays;

/**
 * Utility class for array and matrix operations.
 */
public class ArrayUtil {

    /** Prints positive elements of the int array. */
    public static void printPositive(int[] n) {
        if (n == null) {
            return;
        }
        for (int value : n) {
            if (value > 0) {
                System.out.println(value);
            }
        }
    }

    /** Prints elements of the short array in reverse order. */
    public static void printReverse(short[] s) {
        if (s == null) {
            return;
        }
        for (int i = s.length - 1; i >= 0; i--) {
            System.out.println(s[i]);
        }
    }

    /** Finds and prints the maximum element of the long array. */
    public static void printMax(long[] l) {
        if (l == null || l.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        long max = l[0];
        for (int i = 1; i < l.length; i++) {
            if (l[i] > max) {
                max = l[i];
            }
        }
        System.out.println(max);
    }

    /** Finds and prints the minimum element of the float array. */
    public static void printMin(float[] f) {
        if (f == null || f.length == 0) {
            System.out.println("Array is empty");
            return;
        }
        float min = f[0];
        for (int i = 1; i < f.length; i++) {
            if (f[i] < min) {
                min = f[i];
            }
        }
        System.out.println(min);
    }

    /** Copies elements from array n into array m and returns m. */
    public static int[] copyArray(int[] n) {
        if (n == null) {
            return null;
        }
        int[] m = new int[n.length];
        for (int i = 0; i < n.length; i++) {
            m[i] = n[i];
        }
        return m;
    }

    /** Sums corresponding elements of two equal-size arrays into a third array. */
    public static int[] sumArrays(int[] array1, int[] array2) {
        if (array1 == null || array2 == null || array1.length != array2.length) {
            return new int[0];
        }
        int[] array3 = new int[array1.length];
        for (int i = 0; i < array1.length; i++) {
            array3[i] = array1[i] + array2[i];
        }
        return array3;
    }

    /** Counts how many times k appears in the array. */
    public static int countOccurrences(int[] array, int k) {
        if (array == null) {
            return 0;
        }
        int count = 0;
        for (int value : array) {
            if (value == k) {
                count++;
            }
        }
        return count;
    }

    /** Prints all unique triplets from the array (order does not matter). */
    public static void printUniqueTriplets(int[] array) {
        if (array == null || array.length < 3) {
            return;
        }
        int n = array.length;
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    System.out.println("{" + array[i] + ", " + array[j] + ", " + array[k] + "}");
                }
            }
        }
    }

    /** Sorts the array in descending order in place. */
    public static void sortDescending(int[] array) {
        if (array == null) {
            return;
        }
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] < array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    /** Rearranges the array so that all odd numbers are moved to the end. */
    public static int[] moveOddsToEnd(int[] array) {
        if (array == null) {
            return null;
        }
        int[] result = new int[array.length];
        int index = 0;
        for (int value : array) {
            if (value % 2 == 0) {
                result[index++] = value;
            }
        }
        for (int value : array) {
            if (value % 2 != 0) {
                result[index++] = value;
            }
        }
        return result;
    }

    /** Removes all zero elements from the array. */
    public static double[] removeZeros(double[] array) {
        if (array == null) {
            return null;
        }
        int count = 0;
        for (double value : array) {
            if (value != 0) {
                count++;
            }
        }
        double[] result = new double[count];
        int index = 0;
        for (double value : array) {
            if (value != 0) {
                result[index++] = value;
            }
        }
        return result;
    }

    /** Prints the longest non-decreasing contiguous subarray. */
    public static void printLongestIncreasingSubarray(int[] array) {
        if (array == null || array.length == 0) {
            return;
        }
        int bestStart = 0;
        int bestLen = 1;
        int currStart = 0;
        int currLen = 1;

        for (int i = 1; i < array.length; i++) {
            if (array[i] >= array[i - 1]) {
                currLen++;
            } else {
                currStart = i;
                currLen = 1;
            }
            if (currLen > bestLen) {
                bestLen = currLen;
                bestStart = currStart;
            }
        }

        int[] result = Arrays.copyOfRange(array, bestStart, bestStart + bestLen);
        System.out.println(Arrays.toString(result));
    }

    /** Converts a binary array of 0s and 1s to its decimal value. */
    public static int binaryToDecimal(int[] binary) {
        if (binary == null) {
            return 0;
        }
        int decimal = 0;
        for (int bit : binary) {
            decimal = decimal * 2 + bit;
        }
        return decimal;
    }

    /** Prints all elements strictly above the main diagonal of a matrix. */
    public static void printAboveMainDiagonal(int[][] matrix) {
        if (matrix == null) {
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix[i].length; j++) {
                System.out.println(matrix[i][j]);
            }
        }
    }

    /** Transposes a square matrix across its main diagonal in place. */
    public static void transpose(int[][] matrix) {
        if (matrix == null) {
            return;
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = i + 1; j < matrix.length; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }

    /** Prints YES if the sum of elements in every row is even, otherwise NO. */
    public static void checkEvenRowSums(int[][] matrix) {
        if (matrix == null) {
            System.out.println("NO");
            return;
        }
        for (int[] row : matrix) {
            int sum = 0;
            for (int value : row) {
                sum += value;
            }
            if (sum % 2 != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }

    /** Runs sample tests for all methods. */
    public static void main(String[] args) {
        System.out.println("1. Positive elements:");
        printPositive(new int[]{-3, 0, 5, 12, -1, 7});

        System.out.println("\n2. Reverse short array:");
        printReverse(new short[]{2, 5, 7});

        System.out.println("\n3. Max long:");
        printMax(new long[]{10L, 45L, -3L, 22L});

        System.out.println("\n4. Min float:");
        printMin(new float[]{2.5f, -1.2f, 3.8f, 0.0f});

        System.out.println("\n5. Copy array:");
        System.out.println(Arrays.toString(copyArray(new int[]{1, 2, 3, 4})));

        System.out.println("\n6. Sum arrays:");
        System.out.println(Arrays.toString(sumArrays(
                new int[]{1, 5, 6, 4, 7},
                new int[]{7, 4, 2, 3, 5}
        )));

        System.out.println("\n7. Count occurrences:");
        System.out.println(countOccurrences(new int[]{1, 5, 6, 4, 5}, 5));

        System.out.println("\n8. Unique triplets:");
        printUniqueTriplets(new int[]{1, 5, 6, 4});

        System.out.println("\n9. Sort descending:");
        int[] desc = {1, 5, 6, 4, 9, 7, 1};
        sortDescending(desc);
        System.out.println(Arrays.toString(desc));

        System.out.println("\n10. Odds at the end:");
        System.out.println(Arrays.toString(moveOddsToEnd(new int[]{1, 5, 6, 4, 9, 7, 1})));

        System.out.println("\n11. Remove zeros:");
        System.out.println(Arrays.toString(removeZeros(new double[]{1, 0, 6, 4, 9, 0, 0})));

        System.out.println("\n12. Longest non-decreasing subarray:");
        printLongestIncreasingSubarray(new int[]{1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1});

        System.out.println("\n13. Binary to decimal:");
        System.out.println(binaryToDecimal(new int[]{1, 1, 0, 0, 1, 1}));

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("\n14. Above main diagonal:");
        printAboveMainDiagonal(matrix);

        System.out.println("\n15. Transposed matrix:");
        transpose(matrix);
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }

        System.out.println("\n16. Even row sums:");
        checkEvenRowSums(new int[][]{
                {1, -1, 0, 0},
                {2, -2, 1, -1},
                {9, 7, 1, -17}
        });
        checkEvenRowSums(new int[][]{
                {1, 2, 0, 0},
                {2, -2, 1, -1},
                {9, 7, 1, -17}
        });
    }
}

