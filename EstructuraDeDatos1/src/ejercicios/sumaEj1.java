package ejercicios;

public class sumaEj1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        int[] numeros = {4, 6, 8, 10};
        int suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            suma += numeros[i];
        }

        System.out.println("La suma total es: " + suma);
	}

}
