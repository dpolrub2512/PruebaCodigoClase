package ejerciciosclase;

import java.util.Scanner;

public class Ejemplo_clase2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner (System.in);
		
		
		int a ;
		int b = 18; 
		
		System.out.print("escribe tu edad");
		a = s.nextInt();
		String t = a>b? "si":"no";
		
		System.out.println(t);
		
		s.close();
	}

}
