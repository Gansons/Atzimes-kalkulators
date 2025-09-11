package Rezultati;

import java.util.Scanner;

public class Atzimes_kalkulators {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Cik bus studentu: ");
		int x = scan.nextInt();
		String[] vardi = new String[x];
		
		for(int i=0;i<x;i++) {
			System.out.print("\nIevadi "+(i+1)+" studenta vardu ");
			vardi[i] = scan.next();
		}
		
		System.out.println("Cik bus vertesanu kriteriji");
		int kriteriji = scan.nextInt();
		
		
		for(int i=0;i<x;i++) {
			System.out.println(vardi[i]);
		}

		
		
	}

}