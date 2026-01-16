package h2;

public class H2_Main {

    public static void main(String[] args) {
       //benchmark(7);
       // benchmark(7);
        //benchmark(7);

    }

    public static long[] global = new long[1000];

    public static void benchmark(int n){
        long i = 0;
        long start = System.nanoTime();
        i = fibonacciCached(n);
        System.out.println("Nanosekunden (fibonnaciCached) " + (System.nanoTime() - start));
        start = System.nanoTime();
         i = fibonacci(n);
        System.out.println("Nanosekunden (fibonnaci) " + (System.nanoTime() - start));
        start = System.nanoTime();

        i = fibonacciIterativ(n);
        System.out.println("Nanosekunden (fibonnaciIterativ) " + (System.nanoTime() - start) );
        start = System.nanoTime();





    }

    public static long fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }

    public static long fibonacciCached(int n) {
        if (n < global.length && global[n] != 0) {
            return global[n];
        }
        long fibN = fibonacci(n);
        global[n] = fibN;
        return fibN;
    }

    public static long fibonacciIterativ(int n) {
        int hi = 1;
        int lo = 1;
        if(n ==1 || n == 2){
            return hi;
        }
        else{
            int i = 2;
            while(i < n){
                int temp = hi;
                hi = hi + lo;
                lo = temp;
                i = i+1;
            }
            return hi;


        }
    }


}
