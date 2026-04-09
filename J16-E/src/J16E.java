import java.util.*;
public class J16E {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        if(!scan.hasNextInt()) return;
        int n = scan.nextInt();
        double[][] circles = new double[n][3];
        for (int i = 0; i < n; i++) {
            circles[i][0] = scan.nextDouble();
            circles[i][1] = scan.nextDouble();
            circles[i][2] = scan.nextDouble();
        }
        System.out.println(Arrays.deepToString(circles));
        System.out.println(Arrays.toString(circles[0]));
        System.out.println(circles[0].getClass());
    }

    public static double distance(double[] a1, double[] a2){
        double d = Math.sqrt((a1[0]-a2[0])*(a1[0]-a2[0])+(a1[1]-a2[1])*(a1[1]-a2[1]))-a1[2]-a2[2];
        if(d<=0){
            return 0;
        }else{
            return d;
        }
    }

    public static void min(int n,double[][] circles){
        double sum;
        double[] record = new double[n];
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            if(!visited[i]){
                visited[i] = true;
                record[i] = Double.MAX_VALUE;
                for (int j = 0; j < n; j++) {
                    if(i==j){
                        continue;
                    }
                    double d = distance(circles[i],circles[j]);
                    if(d<record[i]){
                        record[i] = d;
                    }
                }

            }
        }
    }
}
