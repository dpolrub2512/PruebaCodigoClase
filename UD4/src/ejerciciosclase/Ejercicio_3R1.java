package ejerciciosclase;

import java.util.Scanner;

public class Ejercicio_3R1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner (System.in);
		
		
		System.out.println("introduce un numero");
		int dias = s.nextInt();
		
String dia;
		
		switch(dias){
			
			case 1: dia = "Hoy es lunes";
			break;
			case 2: dia = "Hoy es martes";
			break;
			case 3: dia = "Hoy es miercoles";
			break;
			case 4: dia = "Hoy es jueves";
			break;
			case 5: dia = "Hoy es viernes";
			break;
			case 6: dia = "Hoy es sábado";
			break;
			case 7: dia = "Hoy es domingo";
			break;
			default: dia = "este dia no existe";
		}
		System.out.println(dia);
		s.close();
	}

}
