package p1;

public class P1_main {
	
	public static int ggt(int a, int b) {
		if (b == 0) return a;
		return ggt(b, a % b);
		}
	
	public static void multFrac(int z1, int n1, int z2, int n2) {
		int ggt = ggt(z1*z2, n1*n2);
		int z3 = z1*z2/ggt;
		int n3 = n1*n2/ggt;
		System.out.println(z3 + ":" + n3);
		
	}
	
	public static void multFrac(Bruch a, Bruch b) {
		int ggt = ggt(a.z*b.z, a.n*b.n);
		int z = a.z*b.z/ggt;
		int n = a.n*b.n/ggt;
		System.out.println(z + ":" + n);
	}
	
	public static void main(String[] args) {
		

	}

}
