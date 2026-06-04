/*---------------------------------------------------------------------------------------------------------------
 *                          INF1004   Structures de données et algorithmes
 *                          SESSION:  hiver 2023
 *                        	TRAVAIL PRATIQUE #1 - Tour de Hanois
 * 							Yannick Poirier
 * --------------------------------------------------------------------------------------------------------------
 */

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
	static String message = "";

	public static void main(String[] args) throws IOException {
		ToursHanoi toursHanoi = new ToursHanoi(3);
		int choix = -1;

		do { //début boucle de menu
			System.out.println("\nTours:");
			System.out.println(toursHanoi);
			System.out.println("\n[Menu]");
			System.out.println("1: Déterminer le nombre d'anneaux (3 par défaut)");
			System.out.println("2: Réinitialiser les tours");
			System.out.println("3: Jouer un coup");
			System.out.println("4: Montrer la solution");
			System.out.println("5: Quitter");
			System.out.println((message.length() > 0) ? "\n" + message + "\n" : "");
			System.out.print("\nFaites votre choix et appuyez sur ENTER: ");
			choix = getInt(); //Accepte seulement un entier
			message = "";

			switch (choix) { //début logique de menu
			case 1: //Déterminer nombre d'anneaux
				System.out.print("Déterminer le nombre d'anneaux (de 1 à 9, 0 pour annuler): ");
				int nbAnneaux = getInt(); //Nombre d'anneaux
				int max = 9, quitter = 0;
				String erreur = "";
			
				if(nbAnneaux < quitter || nbAnneaux > max) { //Si le nombre fourni est dans la gamme acceptable
					erreur += "Choix invalide! ";
				}

				if(nbAnneaux == quitter || erreur.length() > 0) { //L'utilisateur décide de quitter ou un erreur a lieu
					message = erreur + "Retour au menu.";
					break;
				}

				toursHanoi = new ToursHanoi(nbAnneaux);
				break;

			case 2:
				toursHanoi.reinitialiser();
				message = "Le jeu a été réinitialisé.";
				break;

			case 3:
				System.out.print("\nÀ partir de quelle tour souhaitez-vous déplacer un anneau? ");
				char de = getUppercaseChar();

				System.out.print("Vers quelle tour? ");
				char vers = getUppercaseChar();

				if ((de == 'A' || de == 'B' || de == 'C') && (vers == 'A' || vers == 'B' || vers == 'C') //Si l'utilisateur a choisi l'un des tours
						&& (de != vers)) { //et si l'origine et la destination diffèrent
					toursHanoi.deplacer(de, vers);
					break;
				}
				
				message = "Choix invalide!  Retour au menu.";
				break;

			case 4: //Montrer la solution
				toursHanoi.resoudre();
				break;

			case 5: //Quitter
				System.out.println("\nAu revoir!");
				break;

			default:
				message = "Choix invalide!  Veuillez recommencer.";
				break;
			}
		} while (choix != 5);

		System.exit(0);
	}

	/*
	 * public static char getUppercaseChar()
	 * --------------------------------------
	 * 
	 * Entrée: rien
	 * 
	 * Procès:
	 * 
	 *  Lire l'entrée d'utilisateur.
	 * 
	 * Sortie:
	 * 
	 * 	Si le longueur de l'entrée est 1, retour le char donné.
	 * 	Sinon, retour un char de ' '
	 */
	
	public static char getUppercaseChar() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String input = br.readLine();

		if (input.length() == 1) {
			return Character.toUpperCase(input.charAt(0));
		} else {
			return ' ';
		}
	}

	/*
	 * public static int getInt()
	 * ---------------------------
	 * 
	 * Entrée: rien
	 * 
	 * Procès:
	 * 
	 *  Lire l'entrée d'utilisateur. Essayer de trouver des entiers dans l'entrée.
	 * 
	 * Sortie:
	 * 
	 * 	Si l'entrée contient des entiers, la fonction les retournes
	 * 	Sinon, retour 0
	 */
	
	public static int getInt() throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String input = br.readLine();

		try {
			return Integer.parseInt(input);
		} catch (NumberFormatException e) {
			return 0;
		}
	}
}