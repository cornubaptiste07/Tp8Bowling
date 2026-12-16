package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Une partie de bowling à plusieurs joueurs.
 * Chaque joueur a sa propre PartieMonoJoueur, qui compte ses points.
 * Cette classe gère seulement l'ordre de passage des joueurs.
 */
public class PartieMultiJoueurs implements IPartieMultiJoueurs {

	/** Les noms des joueurs, dans l'ordre de passage */
	private final List<String> noms = new ArrayList<>();

	/** Les parties des joueurs, dans le même ordre que les noms */
	private final List<PartieMonoJoueur> parties = new ArrayList<>();

	/** La position du joueur courant dans les deux listes */
	private int joueurCourant = 0;

	@Override
	public String demarreNouvellePartie(String[] nomsDesJoueurs) throws IllegalArgumentException {
		if (nomsDesJoueurs == null || nomsDesJoueurs.length == 0) {
			throw new IllegalArgumentException("Il faut au moins un joueur");
		}
		noms.clear();
		parties.clear();
		joueurCourant = 0;
		for (String nom : nomsDesJoueurs) {
			noms.add(nom);
			parties.add(new PartieMonoJoueur());
		}
		return prochainTir();
	}

	@Override
	public String enregistreLancer(int nombreDeQuillesAbattues) throws IllegalStateException {
		if (parties.isEmpty()) {
			throw new IllegalStateException("La partie n'est pas démarrée");
		}
		if (!estTerminee()) {
			boolean continueSonTour = parties.get(joueurCourant).enregistreLancer(nombreDeQuillesAbattues);
			if (!continueSonTour) {
				passeAuJoueurSuivant();
			}
		}
		return prochainTir();
	}

	@Override
	public int scorePour(String nomDuJoueur) throws IllegalArgumentException {
		int position = noms.indexOf(nomDuJoueur);
		if (position == -1) {
			throw new IllegalArgumentException("Joueur inconnu");
		}
		return parties.get(position).score();
	}

	/** Après le dernier joueur, on revient au premier */
	private void passeAuJoueurSuivant() {
		joueurCourant = (joueurCourant + 1) % parties.size();
	}

	/**
	 * Les joueurs jouent chacun leur tour : si le joueur courant a fini ses 10 tours,
	 * tous les autres ont fini aussi.
	 */
	private boolean estTerminee() {
		return parties.get(joueurCourant).estTerminee();
	}

	/** @return le message qui annonce le prochain lancer, ou la fin de la partie */
	private String prochainTir() {
		if (estTerminee()) {
			return "Partie terminée";
		}
		PartieMonoJoueur partie = parties.get(joueurCourant);
		return "Prochain tir : joueur " + noms.get(joueurCourant)
				+ ", tour n° " + partie.numeroTourCourant()
				+ ", boule n° " + partie.numeroProchainLancer();
	}
}
