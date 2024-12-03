import java.util.Scanner;
public class DPFib {
    static long[] fibArr;

    public static long fib(int n){

        if(n == 0 || n == 1){
            return 1;
        }
        if(fibArr[n-1] == 0){
            fibArr[n-1] = fib(n-1);
        }
        if(fibArr[n-2] == 0){
            fibArr[n-2] = fib(n-2);
        }
        return fibArr[n-1] + fibArr[n-2];
    }
    public static long oldFib(int n){
        if(n == 0 || n == 1) return 1;
        return fib(n-1) + fib(n-2);
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();

        fibArr = new long[n+1];
        fibArr[0] = 1;
        fibArr[1] = 1;
        long startTime = System.currentTimeMillis();
        System.out.println(fib(n));
        long finTime = System.currentTimeMillis();
        System.out.println("new: " + (finTime-startTime));

        fibArr = new long[n+1];
        fibArr[0] = 1;
        fibArr[1] = 1;
        startTime = System.currentTimeMillis();
        System.out.println(oldFib(n));
        finTime = System.currentTimeMillis();
        System.out.println("old: " + (finTime-startTime));
    }
}
