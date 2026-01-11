package h2;

public class H2_main {
	public static int[] f = new int[1000];
	public static void main(String[] args) {
		benchmark(5);
	}
	
	public static void benchmark(int n) {
		long startZeit = System.nanoTime();
		System.out.println("Die " + n + "te Fibonacci Zahl: " + fibonacci(n));
		System.out.println("Benchmark: " + (System.nanoTime() - startZeit));
		startZeit = System.nanoTime();
		System.out.println("Die " + n + "te Fibonacci Zahl: " + fibonacciCached(n));
		System.out.println("Benchmark: " + (System.nanoTime() - startZeit));
		startZeit = System.nanoTime();
		System.out.println("Die " + n + "te Fibonacci Zahl: " + fibonacciIterativ(n));
		System.out.println("Benchmark: " + (System.nanoTime() - startZeit));
	}
	
	public static int fibonacci(int n) {
		if(n <=  2) return 1;
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
	
	public static int fibonacciCached(int n) {
		if(n <= 2) return 1;
		if(f[n] != 0) return f[n];
		f[n] = fibonacci(n - 1) + fibonacci(n - 2);
		return fibonacci(n - 1) + fibonacci(n - 2);
	}
	
	public static int fibonacciIterativ(int n) {
		int fEins = 1;
		int fZwei = 1;
		int fN = 2;
		if(n <= 2) return 1;
		for(int i = 3; i <= n; i++) {
			fN = fEins + fZwei;
			fEins = fZwei;
			fZwei = fN;
		}
		return fN;
	}
}
	
