import bridges.connect.Bridges;
import bridges.base.LineChart;

import java.util.Random;
import java.util.Arrays;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) throws Exception {

        Bridges bridges = new Bridges(0, "akmathur", "476872046403");

        bridges.setTitle("Sorting Benchmark - Geometric Scaling");
        bridges.setDescription("Bubble vs Merge vs Java Sort");

        // Warm-up JVM
        for (int i = 0; i < 5; i++) {
            int[] temp = randomArray(1000);
            bubbleSort(temp.clone());
            mergeSort(temp.clone(), 0, temp.length - 1);
            Arrays.sort(temp.clone());
        }

        LineChart chart = new LineChart();

        ArrayList<Double> xVals = new ArrayList<>();
        ArrayList<Double> bubbleVals = new ArrayList<>();
        ArrayList<Double> mergeVals = new ArrayList<>();
        ArrayList<Double> javaVals = new ArrayList<>();

        int[] sizes = {100, 200, 400, 800, 1600, 3200};

        for (int n : sizes) {

            int[] arr1 = randomArray(n);
            int[] arr2 = arr1.clone();
            int[] arr3 = arr1.clone();

            long start = System.nanoTime();
            bubbleSort(arr1);
            long bubbleTime = System.nanoTime() - start;

            start = System.nanoTime();
            mergeSort(arr2, 0, arr2.length - 1);
            long mergeTime = System.nanoTime() - start;

            start = System.nanoTime();
            Arrays.sort(arr3);
            long javaTime = System.nanoTime() - start;

            xVals.add((double) n);
            bubbleVals.add((double) bubbleTime);
            mergeVals.add((double) mergeTime);
            javaVals.add((double) javaTime);
        }

        chart.setDataSeries("Bubble", xVals, bubbleVals);
        chart.setDataSeries("Merge", xVals, mergeVals);
        chart.setDataSeries("Java", xVals, javaVals);

        bridges.setDataStructure(chart);
        bridges.visualize();
    }

    static int[] randomArray(int n) {
        Random rand = new Random();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = rand.nextInt(100000);
        return arr;
    }

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
    }

    static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(int[] arr, int left, int mid, int right) {
        int[] L = Arrays.copyOfRange(arr, left, mid + 1);
        int[] R = Arrays.copyOfRange(arr, mid + 1, right + 1);

        int i = 0, j = 0, k = left;

        while (i < L.length && j < R.length) {
            if (L[i] <= R[j])
                arr[k++] = L[i++];
            else
                arr[k++] = R[j++];
        }

        while (i < L.length)
            arr[k++] = L[i++];

        while (j < R.length)
            arr[k++] = R[j++];
    }
}
