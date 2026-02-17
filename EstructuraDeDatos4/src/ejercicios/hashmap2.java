package ejercicios;
import java.util.HashMap;
public class hashmap2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int[] numeros = {5, 3, 8, 5, 2, 3, 9};
        
        HashMap<Integer, Integer> tabla = new HashMap<>();
        
        for (int num : numeros) {
            tabla.put(num, tabla.getOrDefault(num, 0) + 1);
        }
        
        System.out.println("Números duplicados:");
        for (int num : tabla.keySet()) {
            if (tabla.get(num) > 1) {
                System.out.println(num);
            }
        }
	}

}
