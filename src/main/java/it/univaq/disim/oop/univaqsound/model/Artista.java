package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class Artista implements Ricercabile, Serializable {

	private Integer id;
	private String nomeDArte;
	private String biografia;
	private GenereMusicale generePrincipale;
	private List<Album> discografia = new ArrayList<>();

	public Artista() {
	}

	public Artista(Integer id, String nomeDArte, String biografia, GenereMusicale generePrincipale) {
		this.id = id;
		this.nomeDArte = nomeDArte;
		this.biografia = biografia;
		this.generePrincipale = generePrincipale;
	}

	public abstract String getTipoArtista();

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNomeDArte() {
		return nomeDArte;
	}

	public void setNomeDArte(String nomeDArte) {
		this.nomeDArte = nomeDArte;
	}

	public String getBiografia() {
		return biografia;
	}

	public void setBiografia(String biografia) {
		this.biografia = biografia;
	}

	public GenereMusicale getGenerePrincipale() {
		return generePrincipale;
	}

	public void setGenerePrincipale(GenereMusicale generePrincipale) {
		this.generePrincipale = generePrincipale;
	}

	public List<Album> getDiscografia() {
		return discografia;
	}

	public void setDiscografia(List<Album> discografia) {
		this.discografia = discografia;
	}

	public void aggiungiAlbum(Album album) {
		if (album != null && !discografia.contains(album)) {
			discografia.add(album);
			album.setArtista(this);
		}
	}

	public void rimuoviAlbum(Album album) {
		discografia.remove(album);
	}

	@Override
	public boolean corrisponde(String testoRicerca) {
		if (testoRicerca == null || testoRicerca.trim().isEmpty()) {
			return true;
		}
		String q = testoRicerca.toLowerCase();
		return (nomeDArte != null && nomeDArte.toLowerCase().contains(q))
				|| (biografia != null && biografia.toLowerCase().contains(q));
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Artista artista = (Artista) o;
		return Objects.equals(id, artista.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return nomeDArte;
	}
}
