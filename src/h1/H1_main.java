package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {2,3,4,5};
		int[] b = {5,4,3,2};
		System.out.println(isMirrorArray(a,b));
	}
	
	public static boolean isMirrorArray(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		}
		for (int i = 0, j = b.length-1;i< a.length && j>=0; i++, j--) {
			if(a[i]!=b[j]) {
				return false;
			}
		}
		return true;
	}
}
