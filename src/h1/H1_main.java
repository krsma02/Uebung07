package h1;

public class H1_main {

	public static void main(String[] args) {
		Zahl z1 = new Zahl();
		z1.num = 42;
		z1.setEven();
		z1.setPositive();
		z1.setSmall();

		System.out.println("Zahl: " + z1.num);
		System.out.println("even: " + z1.even);
		System.out.println("positive: " + z1.positive);
		System.out.println("small: " + z1.small);

		Zahl z2 = new Zahl();
		z2.num = 123;
		z2.setEven();
		z2.setPositive();
		z2.setSmall();

		System.out.println("\nZahl: " + z2.num);
		System.out.println("even: " + z2.even);
		System.out.println("positive: " + z2.positive);
		System.out.println("small: " + z2.small);
	}
}