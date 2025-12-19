package p2;

import java.util.*;

public class P2_main {
	
	public static int[][] grid = new int[][] {
		{0, -1, 0},
		{-1 ,0,-1},
		{0, 0, 0}
	};
	
	public static void main(String[] args) {
		printGrid(grid);
		System.out.println("---------------");
		minesweeper(grid);
		printGrid(grid);
	}
	
	public static void minesweeper(int[][] a) {
		for(int zeile = 0; zeile < a[0].length; zeile++) {
			for(int spalte = 0; spalte < a.length; spalte++) {
				if(a[zeile][spalte] == 0) {
					for(int i = zeile - 1; i <= zeile + 1; i++) {
						for(int j = spalte - 1; j <= spalte + 1; j++) {
							if(i >= 0 && j >= 0 && i < 3 && j < 3) {
								if(a[i][j] == -1) {
									a[zeile][spalte] += 1;
								}
							}
						}
					}
				}
			}
		}
	}
	
	public static void printGrid(int[][] a) {
		System.out.println(Arrays.toString(a[0]));
		System.out.println(Arrays.toString(a[1]));
		System.out.println(Arrays.toString(a[2]));
	}
}