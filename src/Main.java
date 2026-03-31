import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[n];
        for (int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(m+"\n"+n+"\n"+ Arrays.toString(arr));

        dfs(m,new ArrayList<>(Arrays.asList(1, 2, 3,4)),new ArrayList<>());

        // 你的代码
    }
    public static void dfs(int m, List<Integer> arr, List<Integer> res){
        if(res.size() == m){
            System.out.println(res);
            return;
        }
        for (int i=0;i< arr.size();i++){
            int val = arr.get(i);
            res.add(val);
            arr.remove(i);
            dfs(m,arr,res);
            arr.add(i,val);
            res.remove(res.size()-1);
        }
    }
}