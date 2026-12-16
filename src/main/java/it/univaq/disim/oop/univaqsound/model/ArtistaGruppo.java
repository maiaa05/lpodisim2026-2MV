package it.univaq.disim.oop.univaqsound.model;

import java.util.ArrayList;
import java.util.List;

public class ArtistaGruppo extends Artista {

	private List<Artista> componenti = new ArrayList<>();

	public ArtistaGruppo() {
		super();
	}

	public ArtistaGruppo(Integer id, String nomeDArte, String biografia, GenereMusicale generePrincipale) {
		super(id, nomeDArte, biografia, generePrincipale);
	}

	@Override
	public String getTipoArtista() {
		return "Gruppo";
	}

	public List<Artista> getComponenti() {
		return componenti;
	}

	public void setComponenti(List<Artista> componenti) {
		this.componenti = componenti;
	}

	public void aggiungiComponente(Artista componente) {
		if (componente != null && !componenti.contains(componente)) {
			componenti.add(componente);
		}
	}
}
