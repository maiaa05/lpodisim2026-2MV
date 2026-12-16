package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Utente implements Serializable {

	private Integer id;
	private String username;
	private String password;
	private String nome;
	private String cognome;
	private String email;
	private LocalDate dataNascita;
	private List<Playlist> playlist = new ArrayList<>();
	private CronologiaAscolti cronologia = new CronologiaAscolti();
	private Set<GenereMusicale> preferenzeMusicali = new HashSet<>();

	public Utente() {
	}

	public Utente(Integer id, String username, String password, String nome, String cognome, String email, LocalDate dataNascita) {
		this.id = id;
		this.username = username;
		this.password = password;
		this.nome = nome;
		this.cognome = cognome;
		this.email = email;
		this.dataNascita = dataNascita;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getDataNascita() {
		return dataNascita;
	}

	public void setDataNascita(LocalDate dataNascita) {
		this.dataNascita = dataNascita;
	}

	public List<Playlist> getPlaylist() {
		return playlist;
	}

	public void setPlaylist(List<Playlist> playlist) {
		this.playlist = playlist;
	}

	public CronologiaAscolti getCronologia() {
		return cronologia;
	}

	public void setCronologia(CronologiaAscolti cronologia) {
		this.cronologia = cronologia;
	}

	public Set<GenereMusicale> getPreferenzeMusicali() {
		return preferenzeMusicali;
	}

	public void setPreferenzeMusicali(Set<GenereMusicale> preferenzeMusicali) {
		this.preferenzeMusicali = preferenzeMusicali;
	}
}
