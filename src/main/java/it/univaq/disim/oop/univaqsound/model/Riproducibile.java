package it.univaq.disim.oop.univaqsound.model;

public interface Riproducibile {

	public String getTitoloRiproduzione();

	public int getDurataSecondi();

	default String getDurataFormattata() {
		int tot = getDurataSecondi();
		int minuti = tot / 60;
		int secondi = tot % 60;
		return String.format("%02d:%02d", minuti, secondi);
	}
}
