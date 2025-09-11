package Rezultati;

import java.text.DecimalFormat;
import java.util.Scanner;

public class Atzimes_kalkulators {

	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		DecimalFormat df = new DecimalFormat("0.#");
		int x, y;
		
		do {
		System.out.print("Cik bus studentu: ");
			while(!scan.hasNextInt()) {
				System.out.print("Cik bus studentu: ");
			}
			x = scan.nextInt();
		}while(x <1);
		
		do {
			System.out.print("Cik bus kriteriji: ");
				while(!scan.hasNextInt()) {
					System.out.print("Cik bus kriteriji: ");
				}
				y = scan.nextInt();
			}while(y <1);
		
		
		String[] vardi = new String[x];
		int[]kriterijaSvars = new int[y];
		String [] kriteriji = new String[y];
		int[][] vertejums = new int[x][y];
		double[] semvert = new double[x];
		
		scan.nextLine();
		for(int i=0;i<x;i++) {
			do {
				System.out.println(
						"Ievadi "+(i+1)+". studenta vārdu un uzvārdu: ");
				
				vardi[i] = scan.nextLine().trim();
			}while(!vardi[i].matches("^[\\p{L} ]+$"));
		}
		
	
	
	int maxSvars = 100, sk =1;
	double atlSvars;
	for(int i=0; i<vardi.length;i++) {
		do {
			System.out.println("Ievadi "+(i+1)+". kritēriju: ");
			kriteriji[i] = scan.nextLine().trim();
			
		}while(!vardi[i].matches("^[\\p{L} ]+$"));
		
		do {
			System.out.println(
					"Ievadi "+kriteriji[i]+" svaru (max: "+maxSvars+")");
			while(!scan.hasNextInt()) {
				System.out.println(
						"Ievadi "+kriteriji[i]+" svaru (max: "+maxSvars+")");
			}
			kriterijaSvars[i] = scan.nextInt();
			atlSvars = 
					(maxSvars - kriterijaSvars[i] / (double)(vardi.length - sk));
			
		}while(kriterijaSvars[i] > maxSvars || kriterijaSvars[i] < 5 
				|| i != vardi.length-1 && kriterijaSvars[i] == maxSvars || i == vardi.length-1 && (maxSvars - kriterijaSvars[i] > 0));
		maxSvars -= kriterijaSvars[i];
		sk++;
		scan.nextLine();
	}
	
	for(int i=0; i<vertejums.length;i++) {
		for(int j=0;j<vertejums[i].length;j++) {
			do {
				System.out.println("Ievadi "+vardi[i]+
						" vērtējumu par kritērīju "+kriteriji[j]);
				while(!scan.hasNextInt()) {
					System.out.println("Ievadi "+vardi[i]+
							" vērtējumu par kritērīju "+kriteriji[j]);
					scan.next();
				}
				vertejums[i][j] = scan.nextInt();
			}while(vertejums[i][j] <0 || vertejums[i][j]>10);
		}
	}
	
	double rezultats;
	for(int i=0; i<vardi.length;i++) {
		rezultats =0;
		for(int j=0;j<kriteriji.length;j++) {
			rezultats += 
					((double)kriterijaSvars[j]/100) * vertejums[i][j];
		}
		semvert[i] = rezultats;
	}
	
	System.out.println("Iegūtie vērtējumi:");
	for(int i=0; i<vardi.length;i++) {
		for(int j=0; j<kriteriji.length; j++) {
			System.out.println(
					"Studenta "+vardi[i]+" vērtējums par kritēriju "+ kriteriji[i]+" ir "+vertejums[i][j]+", kura svars ir "+kriterijaSvars[i]);
		}
		System.out.println( 
				"Semestra vērtējums ir "+df.format(semvert[i])+" balles\n");
	}
	scan.close();
	
}}