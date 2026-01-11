package p1;

public class Exponentialdarstellung {
	private double basis;
	private int exponent;
	
	//Konstruktor
	public Exponentialdarstellung(double basis, int exponent) {
		this.basis = basis;
		this.exponent = exponent;
	}
	
	//potenzRekursiv inkl. Hilfsmethode ohne Parameter
	public double potenzRekursiv() {
		return potenzRekursiv(basis, exponent);
	}
	public double potenzRekursiv(double basis, int exponent) {
		if(exponent < 0)  return 1 / potenzRekursiv(basis, -exponent);
		if(exponent == 0) return 1;
		return basis * potenzRekursiv(basis, exponent - 1);
	}
	
	//potenzIterativ inkl. Hilfsmethode ohne Parameter
	public double potenzIterativ() {
		return potenzIterativ(basis, exponent);
	}	
	public double potenzIterativ(double basis, int exponent) {
		double ergebnis = 1;
		int count = exponent;
		while(count != 0) {
			ergebnis = ergebnis * basis;
			count = count > 0 ? count - 1 : count + 1;
		}
		return exponent > 0 ? ergebnis : 1 / ergebnis;
	}

	//Getter und Setter
	public double getBasis() {
		return basis;
	}
	public void setBasis(double basis) {
		this.basis = basis;
	}
	public int getExponent() {
		return exponent;
	}
	public void setExponent(int exponent) {
		this.exponent = exponent;
	}
	
	@Override
	public String toString() {
		return basis + "^" + exponent;
	}
}
