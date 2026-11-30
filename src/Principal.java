import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Scanner lector = null;

		// Atributos del objeto Pelicula
		String titulo;
		int sala;
		boolean asientoOcp;
		int numAsiento, indice, menuP, subM;

		// lista de peliculas
		List<Peliculas> cartelera = new ArrayList<Peliculas>();

		Peliculas pelicula;

		// se crea el primer menu

		do {
			System.out.println("BIENVENIDO AL MENU PRINCIPA  DE CINEPOLIS");
			System.out.println("1--ESCOGER PELICULA");
			System.out.println("2--MOSTRAR");
			System.out.println("3--BUSCAR POR INDICE");
			System.out.println("4--EDITAR");
			System.out.println("5--ELIMINAR");
			System.out.println("6--SALIR");

			// inicializamos el lector para el menu principal
			lector = new Scanner(System.in);
			menuP = lector.nextInt();

			// empezamos a implementar las opciones del menu
			switch (menuP) {
			case 1:

				// Guardar peliculas deseadas
				System.out.println("Ingrese el titulo de la pelicula deseada");
				lector = new Scanner(System.in);
				titulo = lector.nextLine();

				System.out.println("Ingrese la sala deseada");
				lector = new Scanner(System.in);
				sala = lector.nextInt();

				System.out.println("Ingrese el numero de asiento");
				lector = new Scanner(System.in);
				numAsiento = lector.nextInt();

				System.out.println("Verificacion si el asiento esta disponible  true o false");
				lector = new Scanner(System.in);
				asientoOcp = lector.nextBoolean();

				pelicula = new Peliculas(titulo, sala, asientoOcp, numAsiento);

				cartelera.add(pelicula);
				System.out.println("Guardado");

				break;
			case 2:
				if (cartelera.size() > 0) {
					System.out.println(cartelera);
				} else {
					System.out.println("No hay registro de peliculas");
				}

				break;
			case 3:
				// Buscar por indice
				try {
					System.out.println("Ingrese el numero de registro que desea buscar");
					lector = new Scanner(System.in);
					indice = lector.nextInt();

					pelicula = cartelera.get(indice);
					System.out.println(pelicula);

				} catch (Exception e) {
					System.out.println("No tiene registros en el sistema");
				}

				break;
			case 4:
				if (cartelera.isEmpty()) {
					System.out.println("No hay peliculas registradas para su edicion");

				} else {

					// Editar contenido de las peliculas
					System.out.println("Ingrese el nuevo titutlo de la pelicula ");
					lector = new Scanner(System.in);
					indice = lector.nextInt();

					pelicula = cartelera.get(indice);
					System.out.println("Registro encontrado: " + pelicula.getTitulo() + "para editar");

					// Submenu
					do {
						System.out.println("SUBMENU PARA EDITAR");
						System.out.println("1--TITULO");
						System.out.println("2--SALA");
						System.out.println("CONFIRMACION DE ASIENTO");
						System.out.println("REGRESAR AL MENUP");

						lector = new Scanner(System.in);
						subM = lector.nextInt();

						switch (subM) {
						case 1:
							System.out.println("Ingrese el nuevo titulo a desear ");
							lector = new Scanner(System.in);
							titulo = lector.nextLine();

							// Actualizacion de dato
							pelicula.setTitulo(titulo);
							System.out.println("Titulo editado:");
							break;
						case 2:
							System.out.println("Ingrese la nueva sala ");
							lector = new Scanner(System.in);
							sala = lector.nextInt();

							// Actualizacion de dato
							pelicula.setSala(sala);
							System.out.println("Sala editada:");
							break;
						case 3:
							System.out.println("Ingrese el nuevo asiento: ");
							lector = new Scanner(System.in);
							numAsiento = lector.nextInt();

							// Actualizacion de dato
							pelicula.setNumAsiento(numAsiento);
							System.out.println("Asiento editado:");
							break;
						case 4:

							System.out.println("Ingrese confirmacion de asiento");
							lector = new Scanner(System.in);
							asientoOcp = lector.nextBoolean();

							// Actualizacion de dato
							pelicula.setAsientoOcp(asientoOcp);
							System.out.println("Confirmacion editada:");
							break;
						case 5:
							break;

						}

					} while (subM < 5);
				}
				break;
			case 5:
				// Eliminacion de datos
				System.out.println("Ingrese el indice a eliminar ");
				lector = new Scanner(System.in);
				indice = lector.nextInt();

				cartelera.remove(indice);
				System.out.println("Eliminado");

				break;
			case 6:
				System.out.println("Nos vemos regresa pronto, fue un placer atenderte");
				break;

			}

		} while (menuP < 6);

	}

}
