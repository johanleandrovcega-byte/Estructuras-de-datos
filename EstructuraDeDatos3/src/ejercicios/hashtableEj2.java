package ejercicios;
import java.util.Hashtable;
public class hashtableEj2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String[] palabras = {"gato", "perro", "gato", "pájaro", "perro", "gato"};
        
        
        Hashtable<String, Integer> frecuencia = new Hashtable<>();
        
        for (String palabra : palabras) {
            if (frecuencia.containsKey(palabra)) {
                frecuencia.put(palabra, frecuencia.get(palabra) + 1);
            } else {
                frecuencia.put(palabra, 1);
            }
        }
        
        System.out.println("Frecuencia de palabras:");
        for (String palabra : frecuencia.keySet()) {
            System.out.println(palabra + " = " + frecuencia.get(palabra));
        }
	}

}
