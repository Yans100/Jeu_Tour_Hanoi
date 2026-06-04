/*---------------------------------------------------------------------------------------------------------------
 *                          INF1004   Structures de données et algorithmes
 *                          SESSION:  hiver 2023
 *                        	TRAVAIL PRATIQUE #1 - Tour de Hanois
 * 							Yannick Poirier
 * --------------------------------------------------------------------------------------------------------------
 */

public interface Pile<T> {
	public void push(T element); // Ajouter un objet au dessus de la pile
    public Anneau pop(); // Enlever un objet du dessus de la pile
    public Anneau peek(); // Cherche le dernier element de la pile
    public boolean isEmpty(); // V�rifie si la pile est vide
    public boolean isFull(); // V�rifie si la pile est pleine
    public void clear(); // Vider la pile compl�tement
}
