package com.patterns;

public class P21 {
	public static void main(String[] args) {
		int row=4;
		for (int line =3;line <=row; line++) {
		  for(int space=1;space<=row-line;space++) {
			  System.out.print(" ");
		}
		  for (int ast=1;ast<=line;ast++) {
			  System.out.print("* ");
		}
		  for(int space=1;space<=row-line;space++) {
			  System.out.print("  ");
		}
		  for (int ast=1;ast<=line;ast++) {
			  System.out.print("* ");
		}
		  
		  System.out.println();
		}
		for (int line =row; line>=1; line--) {
			for (int space =1; space <=(row-line); space++) {
				System.out.print("  ");
			}
			for (int ast =1; ast <=line; ast++) {
				System.out.print("* ");
			}
			for (int ast =1; ast <=line; ast++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		System.out.print("       *    ");
		}
	}


