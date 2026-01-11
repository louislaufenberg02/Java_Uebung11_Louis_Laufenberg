package p1;

public class P1_main {
	public static void main(String[] args) {
		System.out.println("main Rekusrsivmethode: " + potenzRekursiv(0,-1));
		System.out.println("main Iterativmethode: " + potenzIterativ(0,-1));
		
		Exponentialdarstellung a = new Exponentialdarstellung(0,-1);
		System.out.println("Klasse toString: " + a.toString());
		System.out.println("Klasse Rekursivmethode: " + a.potenzRekursiv());
		System.out.println("Klasse Iterativmethode: " + a.potenzIterativ());
	}
	
	public static double potenzRekursiv(double a, int b) {
		if(b < 0)  return 1 / potenzRekursiv(a, -b);
		if(b == 0) return 1;
		return a * potenzRekursiv(a, b - 1);
	}

	public static double potenzIterativ(double a, int b) {
		double ergebnis = 1;
		int count = b;
		while(count != 0) {
			ergebnis = ergebnis * a;
			count = count > 0 ? count - 1 : count + 1;
		}
		return b > 0 ? ergebnis : 1 / ergebnis;
	}
}
