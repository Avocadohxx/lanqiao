import java.util.*;

public class J16C {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int t = scan.nextInt();
        ArrayList<String> res = new ArrayList<>();
        for (int i = 0; i < t; i++) {
            int n = scan.nextInt();
            scan.nextLine();
            String[] arr = scan.nextLine().split(" ");
            int[] arrInt = new int[arr.length];
            for (int j = 0; j < arr.length; j++) {
                arrInt[j] = Integer.parseInt(arr[j]);
            }
            System.out.println(n);
            System.out.println(Arrays.toString(arrInt));
//            boolean check = check(arrInt);
            boolean check = mathCheck(arrInt);
            res.add(check ? "YES":"NO");
        }

        for (int i = 0; i < res.size(); i++) {
            System.out.println(res.get(i));
        }
    }

    public static int yh(int[] arr){
        int value = 0;
        if(arr.length == 1){
            value = arr[0];
        }else{
            for (int j : arr) {
                value ^= j;
            }
        }
        return value;
    }

    public static boolean check(int[] arrInt){
        boolean check = false;
        for(int j=0;j<arrInt.length-1;j++){
            int[] front = Arrays.copyOfRange(arrInt,0,j+1);
            int[] last = Arrays.copyOfRange(arrInt,j+1,arrInt.length);
            int vf = yh(front);
            int vl = yh(last);
            if(vf == vl){
                check = true;
                break;
            }
        }
        return check;
    }


    public static boolean mathCheck(int[] arrInt){
        boolean check = false;
        if(yh(arrInt) == 0){
            check = true;
        }
        return check;
    }

    public static boolean checkThree(int[] arrInt){
        boolean check = false;
        int total = yh(arrInt);
        int r = 0;
        int count = 0;
        for (int i = 0; i < arrInt.length; i++) {
            r ^= arrInt[i];
            if(r == total){ count ++; }
        }
        if(count >= 2){
            check = true;
        }
        return check;
    }


}
