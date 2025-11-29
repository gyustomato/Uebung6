package h2;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 2, 3, 2, 3 };
		int[] b = { 2, 3, 2, 3 };
		System.out.println(compareArrays(a, b));
	}

	public static boolean compareArrays(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		for (int i = 0; i < a.length; i++) {
			if (a[i] != b[i]) {
				return false;
			}
		}
		return true;

	}
}
