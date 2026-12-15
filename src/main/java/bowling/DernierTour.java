package bowling;

/**
 * Le dixième tour : un spare ou un strike donne droit à un troisième lancer.
 * Il n'y a pas de bonus, le score est la somme des lancers.
 */
class DernierTour extends Tour {

	/**
	 * @param numero le numéro du tour
	 */
	public DernierTour(int numero) {
		super(numero, null); // pas de tour suivant
	}

	@Override
	public boolean estTermine() {
		if (estStrike() || estSpare()) {
			return getNombreLancers() == 3;
		}
		return getNombreLancers() == 2;
	}

	@Override
	public int score() {
		return quillesAbattues();
	}
}
