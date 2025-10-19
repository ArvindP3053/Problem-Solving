import java.util.Arrays;

public class Array_basic {
    public static void main(String[] args) {
        // 1
        int[] arr = new int[5];
        arr[0]=2;
        arr[1]=3;
        arr[2]=1;
        arr[3]=8;
        arr[4]=0;
        System.out.println(arr[0]+" "+arr[1]+" "+arr[2]+" "+arr[3]);
        // 2
        int[] ar = {1,2,3,4,5};
        System.out.println(ar[2]);
        // 3
        int[][] a= {{1,2},{2,3,4},{3,4,5,6},{4,5,6,7,8},{5,6,7,8,9,0}};
        int[] zerothindex = a[2]; // {4,5,6,7,8}
        System.out.println(zerothindex[1]);
        // 4
        int[][] ab= {{1,2},{2,3,4},{3,4,5,6},{4,5,6,7,8},{5,6,7,8,9,0}};
        System.out.println(ab[2][2]); // {3,4,'5',6}


    }
}
