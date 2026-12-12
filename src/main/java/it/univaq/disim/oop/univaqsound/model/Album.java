package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Album implements Ricercabile, Serializable {

	private Integer id;
	private String titolo;
	private int annoPubblicazione;
	private GenereMusicale genere;
	private String copertina;
	private Artista artista;
	private List<Brano> brani = new ArrayList<>();

	public Album() {
	}

	public Album(Integer id, String titolo, int annoPubblicazione, GenereMusicale genere, String copertina, Artista artista) {
		this.id = id;
		this.titolo = titolo;
		this.annoPubblicazione = annoPubblicazione;
		this.genere = genere;
		this.copertina = copertina;
		this.artista = artista;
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

	public int getAnnoPubblicazione() {
		return annoPubblicazione;
	}

	public void setAnnoPubblicazione(int annoPubblicazione) {
		this.annoPubblicazione = annoPubblicazione;
	}

	public GenereMusicale getGenere() {
		return genere;
	}

	public void setGenere(GenereMusicale genere) {
		this.genere = genere;
	}

	public String getCopertina() {
		return copertina;
	}

	public void setCopertina(String copertina) {
		this.copertina = copertina;
	}

	public Artista getArtista() {
		return artista;
	}

	public void setArtista(Artista artista) {
		this.artista = artista;
	}

	public List<Brano> getBrani() {
		return brani;
	}

	public void setBrani(List<Brano> brani) {
		this.brani = brani;
	}

	public void aggiungiBrano(Brano brano) {
		if (brano != null && !brani.contains(brano)) {
			brani.add(brano);
			brano.setAlbum(this);
		}
	}

	public void rimuoviBrano(Brano brano) {
		brani.remove(brano);
	}

	@Override
	public boolean corrisponde(String testoRicerca) {
		if (testoRicerca == null || testoRicerca.trim().isEmpty()) {
			return true;
		}
		String q = testoRicerca.toLowerCase();
		return (titolo != null && titolo.toLowerCase().contains(q))
				|| (artista != null && artista.corrisponde(testoRicerca));
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Album album = (Album) o;
		return Objects.equals(id, album.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return titolo;
	}
}
