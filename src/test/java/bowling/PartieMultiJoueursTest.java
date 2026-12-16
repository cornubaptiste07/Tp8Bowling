package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PartieMultiJoueursTest {

	private static final String[] JOUEURS = { "Pierre", "Paul" };

	private IPartieMultiJoueurs partie;

	@BeforeEach
	void setUp() {
		partie = new PartieMultiJoueurs();
	}

	@Test
	void exempleDeLEnonce() {
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 1", partie.demarreNouvellePartie(JOUEURS));
		assertEquals("Prochain tir : joueur Pierre, tour n° 1, boule n° 2", partie.enregistreLancer(5));
		assertEquals("Prochain tir : joueur Paul, tour n° 1, boule n° 1", partie.enregistreLancer(3));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 1", partie.enregistreLancer(10));
		assertEquals("Prochain tir : joueur Pierre, tour n° 2, boule n° 2", partie.enregistreLancer(7));
		assertEquals("Prochain tir : joueur Paul, tour n° 2, boule n° 1", partie.enregistreLancer(3));
		assertEquals(18, partie.scorePour("Pierre"));
		assertEquals(10, partie.scorePour("Paul"));
	}

	@Test
	void joueurInconnu() {
		partie.demarreNouvellePartie(JOUEURS);
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Jacques"));
	}

	@Test
	void tableauDeJoueursNull() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(null));
	}

	@Test
	void tableauDeJoueursVide() {
		assertThrows(IllegalArgumentException.class, () -> partie.demarreNouvellePartie(new String[0]));
	}

	@Test
	void lancerSansPartieDemarree() {
		assertThrows(IllegalStateException.class, () -> partie.enregistreLancer(5));
	}

	@Test
	void partieComplete() {
		partie.demarreNouvellePartie(JOUEURS);
		// 2 joueurs x 10 tours x 2 lancers = 40 lancers : on s'arrête juste avant le dernier
		for (int i = 0; i < 39; i++) {
			partie.enregistreLancer(1);
		}
		assertEquals("Partie terminée", partie.enregistreLancer(1));
		assertEquals(20, partie.scorePour("Pierre"));
		assertEquals(20, partie.scorePour("Paul"));
	}

	@Test
	void unLancerApresLaFinNeChangeRien() {
		partie.demarreNouvellePartie(JOUEURS);
		for (int i = 0; i < 40; i++) {
			partie.enregistreLancer(1);
		}
		assertEquals("Partie terminée", partie.enregistreLancer(5));
		assertEquals(20, partie.scorePour("Pierre"));
	}

	@Test
	void leDernierTourPeutAvoirTroisLancers() {
		partie.demarreNouvellePartie(new String[] { "Pierre" });
		for (int i = 0; i < 11; i++) {
			partie.enregistreLancer(10);
		}
		assertEquals("Partie terminée", partie.enregistreLancer(10));
		assertEquals(300, partie.scorePour("Pierre"));
	}

	@Test
	void onPeutRecommencerUnePartie() {
		partie.demarreNouvellePartie(JOUEURS);
		partie.enregistreLancer(10);
		assertEquals("Prochain tir : joueur Jacques, tour n° 1, boule n° 1",
				partie.demarreNouvellePartie(new String[] { "Jacques" }));
		assertEquals(0, partie.scorePour("Jacques"));
		assertThrows(IllegalArgumentException.class, () -> partie.scorePour("Pierre"));
	}
}
