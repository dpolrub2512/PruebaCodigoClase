package ejerciciosclase;

public class dh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		{
	        Scanner scanner = new Scanner(System.in);

	        int[] edades = new int[5];
	        double[] alturas = new double[5];

	        int sumaEdades = 0;
	        double sumaAlturas = 0.0;
	        int mayoresDe18 = 0;
	        int alturaMayor175 = 0;

	        // Recoger datos de los alumnos
	        for (int i = 0; i < 5; i++) {
	            System.out.println("Alumno " + (i + 1));

	            System.out.print("Edad: ");
	            edades[i] = scanner.nextInt();
	            sumaEdades += edades[i];
	            if (edades[i] > 18) {
	                mayoresDe18++;
	            }

	            System.out.print("Altura (en metros): ");
	            alturas[i] = scanner.nextDouble();
	            sumaAlturas += alturas[i];
	            if (alturas[i] > 1.75) {
	                alturaMayor175++;
	            }

	            System.out.println();
	        }

	        // Calcular medias
	        double mediaEdad = (double) sumaEdades / 5;
	        double mediaAltura = sumaAlturas / 5;

	        // Mostrar resultados
	        System.out.println("Edad media: " + mediaEdad);
	        System.out.println("Estatura media: " + mediaAltura);
	        System.out.println("Alumnos mayores de 18 años: " + mayoresDe18);
	        System.out.println("Alumnos que miden más de 1.75 metros: " + alturaMayor175);

	        scanner.close();
	}

}
