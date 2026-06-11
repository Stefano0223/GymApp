package main;

import java.io.BufferedReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class EsercizioPalestra {
	static List<Esercizio> listaEsercizio = new ArrayList<>();

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try 	{
			Connection connessione = DriverManager.getConnection("jdbc:mysql://192.168.1.8:3306/db_restore_4_6",
					"stefano", "pippo");
			/*
			 * ResultSet risultato =
			 * statement.executeQuery("select * from club where name like \"%la\"");
			 * while(risultato.next()){ String nomeLocale=risultato.getString(4); String
			 * logoLocale=risultato.getString(2); System.out.println(logoLocale); }
			 */
			int seleziona;
			do {
				seleziona = mostraMenu();
				switch (seleziona) {
				case 1:
					cancellaEsercizi(connessione);
					break;
				case 2:
					inserisciEsercizio(connessione);
					break;
				case 3:
					stampaEsercizi(connessione);
					break;

				default:
					System.exit(0);

				}
			} while (seleziona != 3);

		} catch (SQLException e) {
			System.out.println("Errore");
		}
	}

	public static int mostraMenu() {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("Menù programma");

			System.out.println("1.Inserisci esercizio");

			System.out.println("2.Stampa tutti gli esercizi");

			System.out.println("3.Cancella esercizio");

			System.out.println("Qualsiasi altro numero per uscire");
			int seleziona = scanner.nextInt();
			return seleziona;
		}
	}

	public static void inserisciEsercizio(Connection connessione) throws SQLException {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.println("inserisci l'esercizio");
			String nome = scanner.nextLine();

			System.out.println("Inserisci i kg");
			int peso = scanner.nextInt();

			PreparedStatement inserisci = connessione
					.prepareStatement("insert into esercizi_palestra (nome, peso) values (?,?)");
			inserisci.setString(1, nome);
			inserisci.setInt(2, peso);
			inserisci.execute();
		}
	}

	public static void stampaEsercizi(Connection connessione) throws SQLException {
		Statement statement = connessione.createStatement();
		ResultSet risultato = statement.executeQuery("select * from esercizi_palestra");
		while (risultato.next()) {
			String nomeEsercizio = risultato.getString(2);
			System.out.println(nomeEsercizio);
		}
	}

	public static void cancellaEsercizi(Connection connessione) throws SQLException {
		try (Scanner input = new Scanner(System.in)) {
			System.out.println("Inserisci l'id da cancellare");
			String idEsercizio = input.nextLine();

			PreparedStatement cancella = connessione.prepareStatement("delete from esercizi_palestra where id =?");
			cancella.setString(1, idEsercizio);
			cancella.execute();
		}
	}
}