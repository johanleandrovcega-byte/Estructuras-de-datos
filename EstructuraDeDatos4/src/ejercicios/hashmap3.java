package ejercicios;
import java.util.HashMap;
public class hashmap3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String[][] ventas = {{"camisa", "10"}, {"pantalon", "20"}, {"camisa", "15"}, {"zapatos", "30"}};
	        
	        HashMap<String, Integer> totalVentas = new HashMap<>();
	        
	        for (String[] venta : ventas) {
	            String producto = venta[0];
	            int cantidad = Integer.parseInt(venta[1]);
	            
	            totalVentas.put(producto, totalVentas.getOrDefault(producto, 0) + cantidad);
	        }
	        
	        System.out.println("Total de ventas por producto:");
	        for (String producto : totalVentas.keySet()) {
	            System.out.println(producto + " = " + totalVentas.get(producto));
	        }
	}

}
