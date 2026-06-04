/*---------------------------------------------------------------------------------------------------------------
 *                          INF1004   Structures de données et algorithmes
 *                          SESSION:  hiver 2023
 *                        	TRAVAIL PRATIQUE #1 - Tour de Hanois
 * 							Yannick Poirier
 * --------------------------------------------------------------------------------------------------------------
 */
import java.text.Format;

public class ToursHanoi {
	private final char[] PSEUDOS = { 'A', 'B', 'C' }; // Les alias des tours
	private final int MAX = 3; // Le nombre de tours maximum
	private Tour[] tours; // Les tours dans le jeu
	private int nbAnneaux; // Le nombre des anneaux en jeu
	
	/*
	 * public ToursHanoi(int nbAnneaux)
	 * --------------------------------------
	 * 
	 * Entrée: 
	 * 	
	 * 	int nbAnneaux -> Le nombre d'anneaux dans le jeu
	 * 
	 * Procès:
	 * 
	 *  Initialise l'objet de classe ToursHanoi avec un tableau de tours avec une taille de 3, et le nombre d'anneaux accepté 
	 *  comme argument. Pour chaque position dans le tableau vide, initialise un objet Tour avec le nombre d'anneaux, et un alias.
	 *  Fait appel à reinitialiser() pour vider toutes les tours et pour ajouter tous les anneaux à la première tour.
	 *  
	 * 
	 * Sortie:
	 * 
	 * 	L'objet de jeu ToursHanoi
	 */
	
	public ToursHanoi(int nbAnneaux) {
		this.tours = new Tour[MAX];
		this.nbAnneaux = nbAnneaux;

		for (int i = 0; i < this.MAX; i++) { // Pour chaque emplacement de tour
			this.tours[i] = new Tour(nbAnneaux, PSEUDOS[i]); // Initialise et insère une tour
		}

		reinitialiser();
	}
	
	/*
	 * public void reinitialiser()
	 * --------------------------------------
	 * 
	 * Entrée: 
	 * 	
	 * 	Rien
	 * 
	 * Procès:
	 * 
	 *  Vide toutes les tours et ajoute tous les anneaux à la première tour.
	 *  
	 * Sortie:
	 * 
	 * 	Rien
	 */
	
	public void reinitialiser() {
		for (int i = 0; i < this.MAX; i++) { // Pour chaque tour
			this.tours[i].clear(); // Vide-la
		}

		for (int i = nbAnneaux; i > 0; i--) { // Pour chaque anneaux (en ordre plus grand à plus petit)
			this.tours[0].push(new Anneau(i)); // Mets-le sur la première tour.
		}
	}

	/*
	 * public boolean deplacer(char deAlias, char versAlias)
	 * --------------------------------------
	 * 
	 * Entrée:
	 * 
	 * 	char deAlias -> L'alias de la tour d'origine
	 * 	char versAlias -> L'alias de la tour de déstination
	 * 
	 * Procès:
	 * 
	 *  Vérifie si un déplacement d'un anneau entre deux tours est possible. S'il est possible, la fonction le fait.
	 * 
	 * Sortie:
	 * 
	 * 	true si déplacement effectué
	 * 	false si déplacement non effectué
	 */
	
	public boolean deplacer(char deAlias, char versAlias) {
		int de = aliasVersIndice(deAlias); // La tour de laquelle on transferait un anneaux. C'est un indice qui répresente l'emplacement d'une tour dans tours[]. 
		int vers = aliasVersIndice(versAlias); // La tour à laquelle on transferait un anneaux. C'est un indice qui répresente l'emplacement d'une tour dans tours[].
		int deDiametre; // Le diamètre de l'anneau qu'on déplacerait 
		int versDiametre; // Le diamètre de l'anneau sur laquelle on mettrait un autre anneau

		if (!tours[de].isEmpty() && !tours[vers].isFull()) { // Si la tour d'origine n'est pas vide et la tour de déstination n'est pas pleine
			deDiametre = tours[de].peek().getDiametre(); // Assigne la valeur de l'anneau supérieur de la tour d'origine à deDiametre

			if (!tours[vers].isEmpty()) { // Si la tour de déstination n'est pas vide
				versDiametre = tours[vers].peek().getDiametre(); // Assigne la valeur de l'anneau supérieur de la tour de destination à versDiametre
			} else { // Si la tour de déstination est vide
				versDiametre = 10; // Le diamètre est plus que le maximum valeur possible d'un anneau (9)
			}

			if (deDiametre < versDiametre) { // Si l'anneau à déplacer est plus petit que l'anneau supérieur de la tour de destination
				Anneau anneau = tours[de].pop(); // Enlève l'anneau de la tour d'origine
				this.tours[vers].push(anneau); // Place l'anneau sur le dessus de la tour de déstination
				System.out.println(
					String.format("L'anneau de diamètre %d est déplacé de la tour %c vers la tour %c", deDiametre, deAlias, versAlias)
				);
				return true; // Succès
			}
		}

		System.out.println("Déplacement illégal!");
		return false; // Échec
	}

	/*
	 * private int aliasVersIndice(char alias)
	 * --------------------------------------
	 * 
	 * Entrée:
	 * 
	 * 	char alias -> L'alias d'une tour (i.e. "A", "B", ou "C")
	 * 
	 * Procès:
	 * 
	 *  Convertit un alias de type char à un type int, pour l'utiliser comme indice dans Tour[] (dans ToursHanoi.deplacer())
	 * 
	 * Sortie:
	 * 
	 * 	L'indice de l'alias dans Tour[]	
	 * 
	 */
	
	private int aliasVersIndice(char alias) {
		switch(alias) {
			case 'A': return 0;
			case 'B': return 1;
			case 'C': return 2;
		}
		throw new IllegalArgumentException();
	}

	/*
	 * public void resoudre()
	 * ------------------------
	 * 
	 * Entrée: 
	 * 
	 * 	Rien
	 * 
	 * Procès:
	 * 
	 *  Réinitialise le jeu actuel, puis fait appel à deplacerAuto pour résoudre le jeu 
	 *  récursivement en affichant tous les étapes au même temps.
	 * 
	 * Sortie:
	 * 
	 * 	Rien
	 * 
	 */
	
	public void resoudre() {
		reinitialiser();
		System.out.println("\nSolution :");
		deplacerAuto(nbAnneaux, 'A', 'B', 'C');
	}

	/*
	 * private void deplacerAuto(int nbAnneaux, char deAlias, char interAlias, char versAlias)
	 * --------------------------------------
	 * 
	 * Entrée:
	 * 
	 * 	int nbAnneaux -> Le nombre d'anneau total en jeu. Effectivement, cela fonctionne comme le diamètre d'un anneau dans cette récursion.
	 * 	char deAlias -> L'alias de la tour d'origine
	 * 	char interAlias -> L'alias de la tour médiale
	 * 	char versAlias -> L'alias de la tour de déstination
	 * 
	 * Procès:
	 * 
	 *  Une récursion binaire pour nbAnneaux fois est faite. À chaque récursion (n), 2^(n-1) déplacements 
	 *  d'anneaux aura lieu (3 anneaux en jeu = 3 récursions =  2^0 + 2^1 + 2^2 = 7 déplacements). La fonction fait appel 
	 *  à deplacer() pour faire les déplacements et afficher les messages à la console.
	 * 
	 * Sortie:
	 * 
	 * 	Rien
	 * 
	 */
	
	private void deplacerAuto(int nbAnneaux, char deAlias, char interAlias, char versAlias) {
		if (nbAnneaux == 1) { // Si l'anneau est de diamètre 1
			deplacer(deAlias, versAlias);
		} else {
			deplacerAuto(nbAnneaux - 1, deAlias, versAlias, interAlias);
			deplacer(deAlias, versAlias);
			deplacerAuto(nbAnneaux - 1, interAlias, deAlias, versAlias);
		}
	}

	@Override
	public String toString() {
		String s = tours[0] + "\n" + tours[1] + "\n" + tours[2];
		return s;
	}
}