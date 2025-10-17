package ejerciciosclase;

import java.util.Scanner;

public class Ejercicio_1R1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner (System.in);
		
		System.out.println("\n dias de la semana: ");
		int dias = s.nextInt ();
		String asignatura;
		
		switch(dias){
			
			case 1: asignatura = "Hoy te toca Bd";
			break;
			case 2: asignatura = "Hoy te toca Lg";
			break;
			case 3: asignatura = "Hoy te toca Sis";
			break;
			case 4: asignatura = "Hoy te toca Mt";
			break;
			case 5: asignatura = "Hoy te toca In";
			break;
			default: asignatura = "este dia no hay aisgnartura";
		}
		System.out.println(asignatura);
		s.close();
	}

}
