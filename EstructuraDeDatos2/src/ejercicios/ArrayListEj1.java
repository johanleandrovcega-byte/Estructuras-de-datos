package ejercicios;
import java.util.ArrayList;
public class ArrayListEj1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> frutas = new ArrayList<>();

        frutas.add("Manzana");
        frutas.add("Banano");
        frutas.add("Mango");

        System.out.println("Lista de frutas:");
        
        for (int i = 0; i < frutas.size(); i++) {
            System.out.println(frutas.get(i));
        }
	}

}
