package ejercicios;

public class sumaEj2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] numeros = {3, 6, 9, 12, 15};
	        int suma = 0;

	        for (int i = 0; i < numeros.length; i++) {
	            if (numeros[i] % 2 == 0) {
	                suma += numeros[i];
	            }
	        }

	        System.out.println("La suma de números pares es: " + suma);
	}

}
