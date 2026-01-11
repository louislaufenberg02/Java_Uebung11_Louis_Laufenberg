package p3;

public class P3_main {
	public static void main(String[] args) {
		System.out.println(dreamyBank(1004, 1));
	}
	
	public static int dreamyBank(int kapital, int jahre) {
		if(kapital < 0 || jahre < 0) throw new ArithmeticException(" Schulden sollte man sich nicht vermehren lassen und in die Vergangenheit reisen geht auch nicht");
		if(jahre == 0) return kapital;
		return (int)(dreamyBank(kapital, jahre -1) * 1.05);
	}
}
