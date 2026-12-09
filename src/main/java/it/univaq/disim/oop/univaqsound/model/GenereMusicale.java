package it.univaq.disim.oop.univaqsound.model;

public enum GenereMusicale {
	ROCK("Rock"),
	POP("Pop"),
	JAZZ("Jazz"),
	CLASSICA("Classica"),
	HIP_HOP("Hip-Hop"),
	ELETTRONICA("Elettronica"),
	INDIE("Indie"),
	METAL("Metal"),
	ALTRO("Altro");

	private String nome;

	GenereMusicale(String nome) {
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}

	@Override
	public String toString() {
		return nome;
	}
}
