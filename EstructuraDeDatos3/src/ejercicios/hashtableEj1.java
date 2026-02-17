package ejercicios;
import java.util.Hashtable;
public class hashtableEj1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Hashtable<Integer, String> paises = new Hashtable<>();

	        paises.put(1, "Colombia");
	        paises.put(2, "México");
	        paises.put(3, "Perú");

	        System.out.println("Lista de países:");
	        System.out.println(paises);
	}

}
