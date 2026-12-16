package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CodaRiproduzione implements Riproducibile, Serializable {

	private List<Brano> brani = new ArrayList<>();
	private int indiceCorrente = 0;
	private boolean shuffle = false;
	private String modalitaRepeat = "OFF";

	public void impostaBrani(List<Brano> nuoviBrani, int indiceIniziale) {
		this.brani = new ArrayList<>(nuoviBrani);
		this.indiceCorrente = indiceIniziale;
		if (shuffle && !this.brani.isEmpty()) {
			Brano corrente = this.brani.get(indiceCorrente);
			Collections.shuffle(this.brani);
			this.brani.remove(corrente);
			this.brani.add(0, corrente);
			this.indiceCorrente = 0;
		}
	}

	public Brano getBranoCorrente() {
		if (brani.isEmpty() || indiceCorrente < 0 || indiceCorrente >= brani.size()) {
			return null;
		}
		return brani.get(indiceCorrente);
	}

	public Brano prossimoBrano() {
		if (brani.isEmpty()) {
			return null;
		}
		if ("UNO".equals(modalitaRepeat)) {
			return getBranoCorrente();
		}
		if (indiceCorrente + 1 < brani.size()) {
			indiceCorrente++;
			return getBranoCorrente();
		} else if ("TUTTI".equals(modalitaRepeat)) {
			indiceCorrente = 0;
			return getBranoCorrente();
		}
		return null;
	}

	public Brano branoPrecedente() {
		if (brani.isEmpty()) {
			return null;
		}
		if (indiceCorrente > 0) {
			indiceCorrente--;
		} else if ("TUTTI".equals(modalitaRepeat)) {
			indiceCorrente = brani.size() - 1;
		}
		return getBranoCorrente();
	}

	public boolean isShuffle() {
		return shuffle;
	}

	public void setShuffle(boolean shuffle) {
		this.shuffle = shuffle;
	}

	public String getModalitaRepeat() {
		return modalitaRepeat;
	}

	public void cambiaModalitaRepeat() {
		if ("OFF".equals(modalitaRepeat)) {
			modalitaRepeat = "TUTTI";
		} else if ("TUTTI".equals(modalitaRepeat)) {
			modalitaRepeat = "UNO";
		} else {
			modalitaRepeat = "OFF";
		}
	}

	public List<Brano> getBrani() {
		return brani;
	}

	@Override
	public String getTitoloRiproduzione() {
		Brano c = getBranoCorrente();
		return c != null ? c.getTitoloRiproduzione() : "Nessun brano";
	}

	@Override
	public int getDurataSecondi() {
		return brani.stream().mapToInt(Brano::getDurata).sum();
	}
}
