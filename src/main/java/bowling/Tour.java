package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Un tour de jeu : mémorise ses lancers (deux au maximum) et calcule ses points.
 * Il connaît le tour suivant, car le bonus d'un spare ou d'un strike dépend des
 * lancers suivants.
 */
class Tour {

	/** Nombre de quilles à abattre */
	public static final int NB_QUILLES = 10;

	private final int numero;
	private final Tour suivant;
	private final List<Integer> lancers = new ArrayList<>();

	/**
	 * @param numero  le numéro du tour [1..10]
	 * @param suivant le tour joué juste après celui-ci, null pour le dernier tour
	 */
	public Tour(int numero, Tour suivant) {
		this.numero = numero;
		this.suivant = suivant;
	}

	/**
	 * @return vrai si le joueur a effectué tous les lancers de ce tour
	 */
	public boolean estTermine() {
		return estStrike() || lancers.size() == 2;
	}

	/**
	 * @return le nombre de points rapportés par ce tour, bonus compris
	 */
	public int score() {
		return quillesAbattues() + bonus();
	}

	/**
	 * Enregistre un lancer dans ce tour
	 *
	 * @param quilles le nombre de quilles abattues
	 */
	public void enregistreLancer(int quilles) {
		lancers.add(quilles);
	}

	/**
	 * Somme des premiers lancers effectués à partir de ce tour.
	 * S'il n'y en a pas assez dans ce tour, on continue dans le tour suivant.
	 * Les lancers qui n'ont pas encore été effectués comptent pour 0.
	 *
	 * @param nombre le nombre de lancers à prendre en compte
	 * @return le nombre de quilles abattues par ces lancers
	 */
	public int sommePremiersLancers(int nombre) {
		int somme = 0;
		for (int i = 0; i < nombre && i < lancers.size(); i++) {
			somme += lancers.get(i);
		}
		int lancersManquants = nombre - lancers.size();
		if (lancersManquants > 0 && suivant != null) {
			somme += suivant.sommePremiersLancers(lancersManquants);
		}
		return somme;
	}

	/**
	 * @return le nombre de quilles abattues pendant ce tour, sans bonus
	 */
	public int quillesAbattues() {
		return sommePremiersLancers(lancers.size());
	}

	/**
	 * @return vrai si le premier lancer a abattu toutes les quilles
	 */
	public boolean estStrike() {
		return !lancers.isEmpty() && lancers.get(0) == NB_QUILLES;
	}

	/**
	 * @return vrai si toutes les quilles ont été abattues en deux lancers
	 */
	public boolean estSpare() {
		return !estStrike() && lancers.size() >= 2
				&& lancers.get(0) + lancers.get(1) == NB_QUILLES;
	}

	/**
	 * @return le numéro du prochain lancer dans ce tour [1..3]
	 */
	public int numeroProchainLancer() {
		return lancers.size() + 1;
	}

	public int getNombreLancers() {
		return lancers.size();
	}

	public int getNumero() {
		return numero;
	}

	/** Strike : les 2 lancers suivants, spare : le lancer suivant, sinon 0 */
	private int bonus() {
		if (estStrike()) {
			return suivant.sommePremiersLancers(2);
		}
		if (estSpare()) {
			return suivant.sommePremiersLancers(1);
		}
		return 0;
	}
}
