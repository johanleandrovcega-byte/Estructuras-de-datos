package ejercicios;
import java.util.Hashtable;
public class hashtableEj3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int[] numeros = {4, 7, 2, 7, 1, 4, 9};
	        
	        
	        Hashtable<Integer, Integer> tabla = new Hashtable<>();
	        
	        
	        for (int num : numeros) {
	            if (tabla.containsKey(num)) {
	                tabla.put(num, tabla.get(num) + 1);
	            } else {
	                tabla.put(num, 1);
	            }
	        }
	        
	        System.out.println("Números duplicados:");
	        for (Integer num : tabla.keySet()) {
	            if (tabla.get(num) > 1) {
	                System.out.println(num);
	            }
	        }
	}

}
