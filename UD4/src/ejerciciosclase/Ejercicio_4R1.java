package ejerciciosclase;

public class Ejercicio_4R1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);

        // Pedir el número secreto
        System.out.print("Jugador 1, introduce el número secreto (N): ");
        int numeroSecreto = scanner.nextInt();

       
        int intento;
        int intentosRealizados = 0;

        System.out.println("Jugador 2, intenta adivinar el número:");

        do {
            System.out.print("Introduce tu intento: ");
            intento = scanner.nextInt();
            intentosRealizados++;

            if (intento < numeroSecreto) {
                System.out.println("El número es mayor.");
            } else if (intento > numeroSecreto) {
                System.out.println("El número es menor.");
            } else {
                System.out.println("¡Correcto! Has adivinado el número en " + intentosRealizados + " intentos.");
            }

        } while (intento != numeroSecreto);

        scanner.close();
	}

}
