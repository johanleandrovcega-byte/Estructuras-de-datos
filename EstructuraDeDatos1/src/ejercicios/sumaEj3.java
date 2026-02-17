package ejercicios;

public class sumaEj3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] numeros = {5, 10, 15, 20};
	        int suma = 0;

	        for (int i = 0; i < numeros.length; i++) {
	            suma += numeros[i];
	        }

	        double promedio = (double) suma / numeros.length;

	        System.out.println("El promedio es: " + promedio);
	}

}
