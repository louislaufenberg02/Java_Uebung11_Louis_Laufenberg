package p2;

public class P2_main {
	public static void main(String[] args) {
		System.out.println(logRekursiv(4));
		System.out.println(logIterativ(4));
	}
	
	public static int logRekursiv(int a) {
		if(a < 1) throw new ArithmeticException(a + " ist keine Zweierpotenz");
//		if(a < 1) return logRekursiv(a * 2) - 1; // für 0.5,0.25,... -> Übergabeparameter double a erforderlich, Fehlermeldung bei nicht Zweierpotenzen
		if(a == 1) return 0;
		return logRekursiv(a / 2) + 1;
	}
	
	public static int logIterativ(int a) {
		if(a < 1) throw new ArithmeticException(a + " ist keine Zweierpotenz");
		int ergebnis = 0;
		while(a != 1) {
			a = a / 2;
			ergebnis++;
		}
		return ergebnis;
	}
}
