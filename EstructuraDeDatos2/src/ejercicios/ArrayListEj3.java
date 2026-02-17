package ejercicios;
import java.util.ArrayList;
public class ArrayListEj3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  ArrayList<String> nombres = new ArrayList<>();

	        nombres.add("Carlos");
	        nombres.add("Ana");
	        nombres.add("Luis");

	        String buscar = "Ana";

	        if (nombres.contains(buscar)) {
	            System.out.println("El nombre " + buscar + " está en la lista.");
	        } else {
	            System.out.println("El nombre no está en la lista.");
	        }
	}

}
