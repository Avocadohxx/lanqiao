import java.util.*;

public class J16D {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int m = scan.nextInt();
        scan.nextLine();
        String[] narr = scan.nextLine().split(" ");
        int[] narrInt = new int[narr.length];
        for (int i = 0; i < narr.length; i++) {
            narrInt[i] = Integer.parseInt(narr[i]);
        }
        String[] marr = scan.nextLine().split(" ");
        int[] marrInt = new int[marr.length];
        for (int i = 0; i < marr.length; i++) {
            marrInt[i] = Integer.parseInt(marr[i]);
        }
        // narrInt marrInt
//        System.out.println(Arrays.toString(narrInt));
//        System.out.println(Arrays.toString(marrInt));
        answer(n,m,narrInt,marrInt);
    }
    
    public static boolean isPrime(int s){
        if(s <= 1) return false;
        int sq = (int)Math.sqrt(s);
        for (int i = 2; i <= sq; i++) {
            if(s%i == 0) return false;
        }
        return true;
    }

    public static void answer(int n,int m,int[] narrInt, int[] marrInt){
        int sum = n+m;
        int count = 0;
        List<Integer> res = new ArrayList<Integer>();
        for (int i = 0; i < narrInt.length; i++) {
            for (int j = 0; j < marrInt.length; j++) {
                int sumTemp = narrInt[i]+marrInt[j];
                if(!res.contains(sumTemp)){
                    res.add(sumTemp);
                }
            }
        }
        for (int i = 0; i < res.size(); i++) {

        }
    }
}
