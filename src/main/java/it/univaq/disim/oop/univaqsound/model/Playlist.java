package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Playlist implements Riproducibile, Ricercabile, Serializable {

	private Integer id;
	private String nome;
	private String descrizione;
	private LocalDate dataCreazione;
	private List<Brano> brani = new ArrayList<>();

	public Playlist() {
		this.dataCreazione = LocalDate.now();
	}

	public Playlist(Integer id, String nome, String descrizione) {
		this.id = id;
		this.nome = nome;
		this.descrizione = descrizione;
		this.dataCreazione = LocalDate.now();
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public LocalDate getDataCreazione() {
		return dataCreazione;
	}

	public void setDataCreazione(LocalDate dataCreazione) {
		this.dataCreazione = dataCreazione;
	}

	public List<Brano> getBrani() {
		return brani;
	}

	public void setBrani(List<Brano> brani) {
		this.brani = brani;
	}

	public void aggiungiBrano(Brano brano) {
		if (brano != null) {
			brani.add(brano);
		}
	}

	public void rimuoviBrano(int indice) {
		if (indice >= 0 && indice < brani.size()) {
			brani.remove(indice);
		}
	}

	public void spostaSu(int indice) {
		if (indice > 0 && indice < brani.size()) {
			Collections.swap(brani, indice, indice - 1);
		}
	}

	public void spostaGiu(int indice) {
		if (indice >= 0 && indice < brani.size() - 1) {
			Collections.swap(brani, indice, indice + 1);
		}
	}

	@Override
	public String getTitoloRiproduzione() {
		return nome;
	}

	@Override
	public int getDurataSecondi() {
		return brani.stream().mapToInt(Brano::getDurata).sum();
	}

	@Override
	public boolean corrisponde(String testoRicerca) {
		if (testoRicerca == null || testoRicerca.trim().isEmpty()) {
			return true;
		}
		String q = testoRicerca.toLowerCase();
		return (nome != null && nome.toLowerCase().contains(q))
				|| (descrizione != null && descrizione.toLowerCase().contains(q));
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		Playlist playlist = (Playlist) o;
		return Objects.equals(id, playlist.id);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public String toString() {
		return nome + " (" + brani.size() + " brani - " + getDurataFormattata() + ")";
	}
}
