import java.util.Arrays;
import java.util.Scanner;

// 1-100读入10个数排序
public class Main {


    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int[] a = new int[101];

        for (int i = 0; i < 101; i++) {
            a[i] = 0;
        }

        for (int i = 0; i < n; i++) {
            int m = scan.nextInt();
            a[m]++;
        }
        for (int i = 0; i < 101; i++) {
            for (int j = 0; j < a[i]; j++) {
                System.out.print(i+" ");
            }
        }
        System.out.println();

        int[] b = new int[n];
        System.out.println(Arrays.toString(b));
        String[] parts = scan.nextLine().split(" ");
    }


}
