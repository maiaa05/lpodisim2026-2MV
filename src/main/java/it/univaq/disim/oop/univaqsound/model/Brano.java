package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.util.Objects;

public class Brano implements Riproducibile, Ricercabile, Serializable {

	private Integer id;
	private String titolo;
	private int durata;
	private String testo;
	private GenereMusicale genere;
	private Album album;
	private int numeroAscolti;

	public Brano() {
	}

	public Brano(Integer id, String titolo, int durata, String testo, GenereMusicale genere, Album album) {
		this.id = id;
		this.titolo = titolo;
		this.durata = durata;
		this.testo = testo;
		this.genere = genere;
		this.album = album;
		this.numeroAscolti = 0;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public int getDurata() {
		return durata;
	}

	public void setDurata(int durata) {
		this.durata = durata;
	}

	public String getTesto() {
		return testo;
	}

	public void setTesto(String testo) {
		this.testo = testo;
	}

	public GenereMusicale getGenere() {
		return genere;
	}

	public void setGenere(GenereMusicale genere) {
		this.genere = genere;
	}

	public Album getAlbum() {
		return album;
	}

	public void setAlbum(Album album) {
		this.album = album;
	}

	public int getNumeroAscolti() {
		return numeroAscolti;
	}

	public void setNumeroAscolti(int numeroAscolti) {
		this.numeroAscolti = numeroAscolti;
	}

	public void incrementaAscolti() {
		this.numeroAscolti++;
	}

	public String getNomeArtista() {
		if (album != null && album.getArtista() != null) {
			return album.getArtista().getNomeDArte();
		}
		return "-";
	}

	public String getTitoloAlbum() {
		if (album != null) {
			return album.getTitolo();
		}
		return "-";
	}

	@Override
	public String getTitoloRiproduzione() {
		return titolo + " - " + getNomeArtista();
	}

	@Override
	public int getDurataSecondi() {
		return durata;
	}

	// controlla se la parola cercata compare in titolo, artista o album
	@Override
	public boolean corrisponde(String testoRicerca) {
		if (testoRicerca == null || testoRicerca.trim().isEmpty()) {
			return true;
		}
		String q = testoRicerca.toLowerCase();
		return (titolo != null && titolo.toLowerCase().contains(q))
				|| getNomeArtista().toLowerCase().contains(q)
				|| getTitoloAlbum().toLowerCase().contains(q);
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Brano brano = (Brano) o;
		return Objects.equals(id, brano.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return titolo + " (" + getNomeArtista() + ")";
	}
}
