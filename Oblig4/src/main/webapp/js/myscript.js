document.getElementById("paameldingform").addEventListener("submit", function(event) {
	const fornavn = document.getElementById("fornavn").value.trim();
	const etternavn = document.getElementById("etternavn").value.trim();
	const mobil = document.getElementById("mobil").value.trim();
	const passord = document.getElementById("passord").value;
	const passordRepetert = document.getElementById("passordRepetert").value;

	const mobilRegex = /^\d{8}$/; // eksakt 8 siffer
	const navnRegex = /^[A-ZÆØÅ][a-zæøåA-ZÆØÅ \-]{1,19}$/; // Stor forbokstav, 2-20 tegn

	if (!navnRegex.test(fornavn) || !navnRegex.test(etternavn)) {
		alert("Fornavn og etternavn må starte med stor bokstav og være 2–20 tegn.");
		event.preventDefault();
	} else if (!mobilRegex.test(mobil)) {
		alert("Mobilnummer må være 8 siffer.");
		event.preventDefault();
	} else if (passord.length < 6) {
		alert("Passord må være minst 6 tegn.");
		event.preventDefault();
	} else if (passord !== passordRepetert) {
		alert("Passordene er ikke like.");
		event.preventDefault();
	}

});