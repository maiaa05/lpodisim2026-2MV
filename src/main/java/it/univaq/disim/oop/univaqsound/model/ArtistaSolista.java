package it.univaq.disim.oop.univaqsound.model;

public class ArtistaSolista extends Artista {

	private String nome;
	private String cognome;

	public ArtistaSolista() {
		super();
	}

	public ArtistaSolista(Integer id, String nomeDArte, String biografia, GenereMusicale generePrincipale, String nome, String cognome) {
		super(id, nomeDArte, biografia, generePrincipale);
		this.nome = nome;
		this.cognome = cognome;
	}

	@Override
	public String getTipoArtista() {
		return "Solista";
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
}
