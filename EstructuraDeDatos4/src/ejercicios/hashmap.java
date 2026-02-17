package ejercicios;
import java.util.HashMap;
public class hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String[] palabras = {"manzana", "pera", "manzana", "banana", "pera", "manzana"};
	        
	        HashMap<String, Integer> frecuencia = new HashMap<>();
	        
	        for (String palabra : palabras) {
	            frecuencia.put(palabra, frecuencia.getOrDefault(palabra, 0) + 1);
	        }
	        
	        System.out.println("Frecuencia de palabras:");
	        for (String palabra : frecuencia.keySet()) {
	            System.out.println(palabra + " = " + frecuencia.get(palabra));
	        }
	}

}
