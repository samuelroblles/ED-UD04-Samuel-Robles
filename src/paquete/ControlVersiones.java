package paquete;
import java.util.Scanner;
public class ControlVersiones {

	public static void main(String[] args) {
		System.out.println("Inicio del proyecto");
		System.out.println("Trabajando con git");
		Scanner teclado = new Scanner(System.in);
		int numero = 0;
		
		System.out.println("Introduce un numero");
		numero = teclado.nextInt();
		System.out.println(numero);
		System.out.println("Cambio realizado desde GitHub");
		System.out.println("Estamos trabajando en ramaDatos");
	}

}
