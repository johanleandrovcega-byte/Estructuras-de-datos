package ejercicios;
import java.util.ArrayList;
public class ArrayListEj2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  ArrayList<String> colores = new ArrayList<>();

	        colores.add("Rojo");
	        colores.add("Azul");
	        colores.add("Verde");

	        System.out.println("Lista original: " + colores);

	        colores.remove("Azul");

	        System.out.println("Lista después de eliminar Azul: " + colores);
	}

}
