package ExamenPractico;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExamenPractico {
	static Scanner entrada = new Scanner(System.in);
	static int votos;
	static int opcion;

	public static void main(String[] args) {

		List<String> nombre = new ArrayList<>();
		List<Integer> cantVotos = new ArrayList<>();

		menu(nombre, cantVotos);

	}

	private static void menu(List<String> nombre, List<Integer> cantVotos) {
		do {
			opciones();
			switch (opcion) {

			case 1:
				AgregarProyecto(nombre, cantVotos);
				break;
			case 2:
				ModificarVotos(nombre, cantVotos);
				break;
			case 3:
				OrdenarVotos(nombre, cantVotos);
				break;
			case 4:
				MostrarPodio(nombre, cantVotos);
				break;
			case 5:
				consultarJurado(nombre, cantVotos);
				break;
			case 6:
				salir();
				break;
			default:
				System.err.println("opcion no valida");
				break;
			}
		} while (opcion != 6);
	}

	private static void opciones() {
		System.out.println("1.Agregar Proyecto");
		System.out.println("2.Modificar votos");
		System.out.println("3.Ordenar por votos");
		System.out.println("4.Mostrar el podio");
		System.out.println("5.Consultar al jurado");
		System.out.println("6.Salir");
		System.out.print("Seleccione una opcion:");
		opcion = entrada.nextInt();
	}

	private static void AgregarProyecto(List<String> nombre, List<Integer> cantVotos) {
		System.out.print("Ingrese el nombre del proyecto: ");
		String proyectos = entrada.next();
		nombre.add(proyectos);
		do {
			System.out.print("Ingrese la cantidad de votos recibidos: ");
			votos = entrada.nextInt();
		} while (votos < 0);
		cantVotos.add(votos);
		System.out.println("Proyecto Guardado exitosamente");
	}

	private static void ModificarVotos(List<String> nombre, List<Integer> cantVotos) {
		System.out.println("Ingrese el nombre de el proyecto que desee modificar:");
		String proyectoAbuscar = entrada.next();
		int posiLista = nombre.indexOf(proyectoAbuscar);
		if (posiLista != -1) {
			System.out.println("El Proyecto fue encontrado en la posicion " + posiLista);
			System.out.println("Ingrese la nueva cantidad de votos de el Proyecto " + proyectoAbuscar);
			int nuevoVotos = entrada.nextInt();
			cantVotos.set(posiLista, nuevoVotos);
		} else {
			System.err.println("El Proyecto no fue encontrado");
		}
	}

	private static void OrdenarVotos(List<String> nombre, List<Integer> cantVotos) {
		for (int i = 1; i < cantVotos.size(); i++) {
			int VotosActual = cantVotos.get(i);
			String nombreActual = nombre.get(i);
			int j = i - 1;

			while (j >= 0 && cantVotos.get(j) < VotosActual) {
				cantVotos.set(j + 1, cantVotos.get(j));
				nombre.set(j + 1, nombre.get(j));
				j--;
			}
			cantVotos.set(j + 1, VotosActual);
			nombre.set(j + 1, nombreActual);

		}
		System.out.println("Ordenamiento de votos " + cantVotos);

	}

	private static void MostrarPodio(List<String> nombre, List<Integer> cantVotos) {
		for (int i = 1; i < cantVotos.size(); i++) {
			int VotosActual = cantVotos.get(i);
			String nombreActual = nombre.get(i);
			int j = i - 1;

			while (j >= 0 && cantVotos.get(j) < VotosActual) {
				cantVotos.set(j + 1, cantVotos.get(j));
				nombre.set(j + 1, nombre.get(j));
				j--;
			}
			cantVotos.set(j + 1, VotosActual);
			nombre.set(j + 1, nombreActual);
		}
		System.out.println("-----------------TOP votos---------------");

		for (int i = 0; i < 3; i++) {

			System.out.println(i + 1 + "° " + nombre.get(i) + "= " + cantVotos.get(i));
		}
	}

	private static void consultarJurado(List<String> nombre, List<Integer> cantVotos) {
	}

	private static void salir() {
		System.out.println("Nos vemos.");
	}
}