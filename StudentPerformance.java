import java.util.*;

public class StudentPerformance{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        double avg = Arrays.stream(arr).average().getAsDouble();
        int min=Arrays.stream(arr).min().getAsInt();
        int max=Arrays.stream(arr).max().getAsInt();
        
        int pcount = 0;
        for(int i=0; i<n; i++){
            if(arr[i]>=40){
                pcount++;
            }
        }
        int fcount = n - pcount;

        Arrays.sort(arr);

        System.out.printf("Average: %.2f",avg);
        System.out.println("\nHighest: "+max);
        System.out.println("Lowest: "+min);
        System.out.println("Number of passed students: "+pcount);
        System.out.println("Number of failed students: "+fcount);
        for(int i=n-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
    }
}