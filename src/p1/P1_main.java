package p1;

import java.util.*;

public class P1_main {
	public static void main(String[] args) {
		int[] a = randomArray(5);
		int[] b = randomArray2(5);
		int[] c = randomArray3();
		int[] d = randomArray4(5);
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		System.out.println(Arrays.toString(c));
		System.out.println(Arrays.toString(d));
	}

	
	public static int[] randomArray(int x) {
		int[] a = new int[x];
		Random r = new Random();
		for(int i = 0; i < x; i++) {
			a[i] = r.nextInt();
		}
		return a;
	}
	
	public static int[] randomArray2(int x) {
		int[] a = new int[x];
		Random r = new Random();
		for(int i = 0; i < x; i++) {
			a[i] = r.nextInt(x);
		}
		return a;
	}
	
	public static int[] randomArray3() {
		int[] a = new int[6];
		Random r = new Random();
		for(int i = 0; i < 6; i++) {
			a[i] = r.nextInt(21) + 55;
		}
		return a;
	}
	
	public static int[] randomArray4(int n) {
		int[] a = new int[n + 1];
		Random r = new Random();
		int sum = 0;
		for(int i = 0; i < n; i++) {
			a[i] = r.nextInt(50) + 1;
			sum += a[i];
		}
		int mittelwert = sum / n;
		a[n] = mittelwert;
		return a;
	}
}
