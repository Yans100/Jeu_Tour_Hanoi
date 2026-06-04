/*---------------------------------------------------------------------------------------------------------------
 *                          INF1004   Structures de données et algorithmes
 *                          SESSION:  hiver 2023
 *                        	TRAVAIL PRATIQUE #1 - Tour de Hanois
 * 							Yannick Poirier
 * --------------------------------------------------------------------------------------------------------------
 */

public class Tour implements Pile<Anneau> {

	private Anneau[] tour; // Le contenu d'une tour
	private int top; // Le remplissage d'une tour, un compteur
	private char alias; // Le nom d'une tour, ex : "A", "B", "C"

	public Tour(int taille, char alias) {
		this.tour = new Anneau[taille];
		this.top = -1;
		this.alias = alias;
	}

	public void push(Anneau anneau) { // Ajouter 1 au compteur, et ajouter un anneau au dessus de cette tour. Retourner l'anneau ajouter.
		this.tour[++top] = anneau;
	}

	public Anneau pop() { // Enlever un anneau du dessus de cette tour, et enlever 1 au compteur. Retourner l'anneau enlev�.
		return this.tour[top--];
	}

	public Anneau peek() { // Retourner l'anneau au sup�rieur
		return this.tour[top];
	}

	public boolean isEmpty() { // Retourner si la tour est vide
		return (top == -1);
	}

	public boolean isFull() { // Retourner si la tour est pleine
		return (top == tour.length - 1);
	}

	public void clear() { // Vider compl�tement la tour
		while (!this.isEmpty()) { // Pendant la tour contient des anneaux
			this.pop(); // Enl�ve un anneau
		}
	}

	public char getAlias() { // Retourner l'alias de cette tour
		return alias;
	}

	@Override
	public String toString() {
		String s = alias + ": ";

		for (int i = 0; i < tour.length; i++) {
			if (i <= top) {
				s += tour[i].getDiametre();
			} else {
				s += "-";
			}
		}

		return s;
	}
}