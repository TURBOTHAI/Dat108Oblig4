package modulerController.Oblig4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class FestController {
	@Autowired
	private DeltagerRepository repo;

	@GetMapping("/paamelding")
	public String visPaameldingSkjema() {
		return "paamelding_med_melding"; // viser /WEB-INF/views/paamelding_med_melding.jsp
	}

	@PostMapping("/paamelding")
	public String mottaPaamelding(@RequestParam String fornavn, @RequestParam String etternavn,
			@RequestParam String mobil, @RequestParam String passord, @RequestParam String passordRepetert,
			@RequestParam String kjonn, RedirectAttributes ra) {

		if (!passord.equals(passordRepetert)) {
			ra.addFlashAttribute("feilmelding", "Påmeldingsdetalger er ugyldige");
			return "redirect:/paamelding"; // Redirect tilbake til skjemaet

		}

		if (repo.finnes(mobil)) {
			ra.addAttribute("feilmelding", "Deltager med dette mobilnummeret finnesa allered");
			return "redirect:/paamelding";

		}
		
		Deltager ny = new Deltager(fornavn, etternavn, mobil, passord, kjonn);
	    repo.leggTil(ny);

		ra.addFlashAttribute("fornavn", fornavn);
		ra.addFlashAttribute("etternavn", etternavn);
		ra.addFlashAttribute("mobil", mobil);
		ra.addFlashAttribute("kjonn", kjonn);

		return "redirect:/paameldt";

	}

	@GetMapping("/deltagerliste")
	public String visListe(Model model) {
		model.addAttribute("deltagere",repo.hentAlle());
		return "deltagerliste"; // Spring leter etter /WEB-INF/views/deltagerliste.jsp
	}

	@GetMapping("/paameldt")
	public String visPaameldt() {
		return "paameldt";
	}

}