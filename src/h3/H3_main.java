package h3;

public class H3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 1, 3, 3, 2 };
		int[] b = { 3, 3, 1, 2 };
		System.out.println(compareArraysVal(a, b));
	}

	public static boolean compareArraysVal(int[] a, int[] b) {
		sortArray(a);
		sortArray(b);
		return h2.H2_main.compareArrays(a, b);
	}

	public static void sortArray(int[] eingabe) {
		for (int i = 0; i < eingabe.length - 1; i++) {
			for (int j = 0; j < eingabe.length - 1; j++) {
				if (eingabe[j] > eingabe[j + 1]) {
					int aktuell = eingabe[j];
					eingabe[j] = eingabe[j + 1];
					eingabe[j + 1] = aktuell;
				}
			}
		}
	}
}
