import java.sql.SQLException;
import java.util.Scanner;

import BBDD.FutbolistaConnect;
import BBDD.TaldeaConnect;
import Modelo.Futbolista;
import Modelo.Taldea;

public class FutbolAPP {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		int opcion = 0;
		FutbolistaConnect futcon = new FutbolistaConnect();
		TaldeaConnect talcon = new TaldeaConnect();
		Scanner sc = new Scanner(System.in);
		do {
			mostrarMenu();
			opcion = Integer.parseInt(sc.nextLine());
			switch (opcion) {
			case 1:
				todosLosFutbolistas(futcon);

				break;
			case 2:
				todosLosEquipos(talcon);
				break;

			case 3:
				nuevoFutbolista(futcon, talcon);

				break;

			case 4:
				nuevoEquipo(talcon);

				break;
			case 5:
				System.out.println("Introduce el ID del jugador a visualizar");
				Scanner scan = new Scanner(System.in);
				String idJugador = scan.nextLine();
				System.out.println(futcon.getFutbolistaDesdeID(idJugador));

				break;

			case 6:
				System.out.println("Introduce el ID del grupo a visualizar");
				scan = new Scanner(System.in);
				int idEquipo = Integer.parseInt(scan.nextLine());
				System.out.println(talcon.getEquipoDesdeID(idEquipo));
				break;

			case 7:
				System.out.println("Fin programa");
				break;
			default:
				break;

			}
		} while (opcion != 7);

	}

	private static void nuevoEquipo(TaldeaConnect talcon) throws SQLException {
		Scanner scan = new Scanner(System.in);
		System.out.println("Introduce el ID del nuevo equipo:");
		int idEquipo = Integer.parseInt(scan.nextLine());
		System.out.println("Introduce el nombre del nuevo equipo:");
		String nombreEquipo = scan.nextLine();
		System.out.println("Introduce la población del nuevo equipo:");
		String ciudad = scan.nextLine();

		Taldea equipoCrear = new Taldea();
		equipoCrear.setIdTaldea(idEquipo);
		equipoCrear.setIzena(nombreEquipo);
		equipoCrear.setHerria(ciudad);
		talcon.crearEquipo(equipoCrear);
	}

	private static void nuevoFutbolista(FutbolistaConnect futcon, TaldeaConnect talcon) throws SQLException {
		Scanner scan = new Scanner(System.in);
		boolean existe=false;
		System.out.println("Introduce el ID del nuevo jugador:");
		String idJugador = scan.nextLine();
		System.out.println("Introduce el nombre del nuevo jugador:");
		String nombreJugador = scan.nextLine();
		System.out.println("Introduce el apellido del nuevo jugador:");
		String apellidoJugador = scan.nextLine();
		System.out.println("Introduce el ID del equipo del nuevo jugador:");
		int equipoJugador = Integer.parseInt(scan.nextLine());
		System.out.println("Introduce el salario del nuevo jugador:");
		double salario = Double.parseDouble(scan.nextLine());
		
		for (int i = 0; i < talcon.getEquipos().size(); i++) {
			if (equipoJugador == talcon.getEquipos().get(i).getIdTaldea()) {
				Futbolista futCrear = new Futbolista();
				futCrear.setIdTaldea(equipoJugador);
				futCrear.setNan(idJugador);
				futCrear.setIzena(nombreJugador);
				futCrear.setAbizena(apellidoJugador);
				futCrear.setSoldata(salario);
				System.out.println(futCrear.toString());
				futcon.crearFutbolista(futCrear);
				existe=true;
				break;

			} 
		}
		if (existe==false) {
			System.out.println("El equipo no existe");
		}
	}

	private static void todosLosEquipos(TaldeaConnect talcon) throws SQLException {
		System.out.println("Listado de equipos:");
		for (int i = 0; i < talcon.getEquipos().size(); i++) {
			System.out.println(talcon.getEquipos().get(i).toString());

		}
	}

	private static void todosLosFutbolistas(FutbolistaConnect futcon) throws SQLException {
		System.out.println("Listado de futbolistas:");
		for (int i = 0; i < futcon.getFutbolistas().size(); i++) {
			System.out.println(futcon.getFutbolistas().get(i).toString());

		}
	}

	private static void mostrarMenu() {
		System.out.println("BBDD de futbol");
		System.out.println("¿Qué quieres hacer?");
		System.out.println("1- Visualizar todos los jugadores.");
		System.out.println("2- Visualizar todos los equipos.");
		System.out.println("3- Añadir jugador.");
		System.out.println("4- Añadir equipo.");
		System.out.println("5- Visualizar jugador por ID.");
		System.out.println("6- Visualizar equipo por ID.");
		System.out.println("7- Salir.");

	}

}