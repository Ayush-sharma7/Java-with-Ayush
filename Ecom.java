import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

class Ecom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] sales = new int[n];
        for (int i = 0; i < n; i++) {
            sales[i] = sc.nextInt();
        }

        int toSearch = sc.nextInt();

        int sum = Arrays.stream(sales).sum();
        int max = Arrays.stream(sales).max().orElse(0);
        int min = Arrays.stream(sales).min().orElse(0);
        double average = Arrays.stream(sales).average().orElse(0.0);

        long aboveAverage = Arrays.stream(sales)
                .filter(value -> value > average)
                .count();

        int[] positions = IntStream.range(0, sales.length)
                .filter(i -> sales[i] == toSearch)
                .toArray();

        Arrays.sort(sales);

        System.out.printf(
                "Total:%d,Average:%.2f,Max:%d,Min:%d,AboveAverageDays:%d,SearchPositions:%s,SortedSales:%s%n",
                sum,
                average,
                max,
                min,
                aboveAverage,
                Arrays.toString(positions),
                Arrays.toString(sales)
        );

        sc.close();
    }
}