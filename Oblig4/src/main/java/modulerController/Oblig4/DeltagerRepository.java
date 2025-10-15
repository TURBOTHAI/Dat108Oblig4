package modulerController.Oblig4;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class DeltagerRepository {

	private List<Deltager> deltagere = new ArrayList<>();

	public DeltagerRepository() {
		deltagere.add(new Deltager("Arne", "Arnesen", "90111111", "test123", "mann"));
		deltagere.add(new Deltager("Roger", "Johan", "11122222", "test456", "kvinne"));
		deltagere.add(new Deltager("Rene", "Roald", "33334456", "test789", "mann"));
		deltagere.add(new Deltager("Simine", "Kniksen", "98757463", "test986", "kvinne"));
		deltagere.add(new Deltager("Adolf", "Rolf", "09998999", "test523", "mann"));
	}

	public List<Deltager> hentAlle() {
		return deltagere.stream()
				.sorted(Comparator.comparing(Deltager::getFornavn)
						.thenComparing(Deltager::getEtternavn)).toList();
		// denne metoden returnerer sortert etter fornavn også etternavn

	}

	public void leggTil(Deltager d) {
		deltagere.add(d);

	}

	public boolean finnes(String mobil) {
		return deltagere.stream().anyMatch(d -> d.getMobil().equals(mobil));

	}

}
