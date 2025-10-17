package ejerciciosclase;

import java.util.Scanner;

public class Ejercicio_2R1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner (System.in);
		
	System.out.println("dime la hora");
	
	int hora = s.nextInt();
	
	if (hora>=6 && hora<=12) {
		System.out.println("buenos dias");
	}else if (hora>=13 && hora<=20) {
		System.out.println("buenas tardes");
	}else if (hora>=21 || hora<=5) {
	    System.out.println("buenas noches");
	}else{
		System.out.println("Error");
	
		s.close();
	}
	}

}
