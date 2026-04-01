package Taller1_JoaquinBerenguela;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
	
	private static String[] listaUsuarios;
	private static String[] listaRegistros = new String[300];
	private static Scanner s;
	
	public static void main(String[] args) {
		
		menu();
		
	}
	
	public static void menu() {
		s = new Scanner(System.in);
		
		int opcion = 0;
		
		while(opcion != 3) {
			
			System.out.println("1) Menu de Usuarios");
			System.out.println("2) Menu de Analisis");
			System.out.println("3) Salir");
			
			opcion = s.nextInt();
			
			switch(opcion){
			case 1:
				menuUsuarios();
				break;
			case 2:
				menuAnalisis();
				break;
			case 3:
				System.out.println("");
				break;
			}
			
		}
		
	}
	
	public static void lecturaUsuarios() throws FileNotFoundException {
		s = new Scanner(new File("Usuarios"));
		
		while (s.hasNextLine()) {
			
			String linea = s.nextLine();
			String[] partes = linea.split(";");
			
			String nombre = partes[0];
			String contraseña = partes[1];
			
			
			
		}
	}
	
}
