package bowling;

import java.util.LinkedList;
import java.util.List;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {

	private static final int NB_TOURS = 10;

	/** Les 10 tours de la partie, dans l'ordre où ils sont joués */
	private final List<Tour> tours = new LinkedList<>();

	/** Nombre de tours déjà terminés, donc aussi l'indice du tour courant */
	private int nombreToursTermines = 0;

	/**
	 * Constructeur.
	 * On crée les tours en partant du dernier, car chaque tour doit
	 * connaître son suivant.
	 */
	public PartieMonoJoueur() {
		Tour suivant = new DernierTour(NB_TOURS);
		tours.add(suivant);
		for (int numero = NB_TOURS - 1; numero >= 1; numero--) {
			suivant = new Tour(numero, suivant);
			tours.add(0, suivant);
		}
	}

	/**
	 * Cette méthode doit être appelée à chaque lancer de boule
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce lancer
	 * @throws IllegalStateException si la partie est terminée
	 * @return vrai si le joueur doit lancer à nouveau pour continuer son tour, faux sinon
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTerminee()) {
			throw new IllegalStateException("La partie est terminée");
		}
		Tour tour = tourCourant();
		tour.enregistreLancer(nombreDeQuillesAbattues);
		if (tour.estTermine()) {
			nombreToursTermines++;
			return false;
		}
		return true;
	}

	/**
	 * Cette méthode donne le score du joueur.
	 * Si la partie n'est pas terminée, on considère que les lancers restants
	 * abattent 0 quille.
	 * @return Le score du joueur
	 */
	public int score() {
		int total = 0;
		for (Tour tour : tours) {
			total += tour.score();
		}
		return total;
	}

	/**
	 * @return vrai si la partie est terminée pour ce joueur, faux sinon
	 */
	public boolean estTerminee() {
		return nombreToursTermines == NB_TOURS;
	}

	/**
	 * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
	 */
	public int numeroTourCourant() {
		return estTerminee() ? 0 : tourCourant().getNumero();
	}

	/**
	 * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le jeu
	 *         est fini
	 */
	public int numeroProchainLancer() {
		return estTerminee() ? 0 : tourCourant().numeroProchainLancer();
	}

	private Tour tourCourant() {
		return tours.get(nombreToursTermines);
	}
}
