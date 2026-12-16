package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class VoceCronologia implements Serializable {

	private Brano brano;
	private LocalDateTime dataOra;
	private int durataAscoltata;

	public VoceCronologia() {
	}

	public VoceCronologia(Brano brano, LocalDateTime dataOra, int durataAscoltata) {
		this.brano = brano;
		this.dataOra = dataOra;
		this.durataAscoltata = durataAscoltata;
	}

	public Brano getBrano() {
		return brano;
	}

	public void setBrano(Brano brano) {
		this.brano = brano;
	}

	public LocalDateTime getDataOra() {
		return dataOra;
	}

	public void setDataOra(LocalDateTime dataOra) {
		this.dataOra = dataOra;
	}

	public int getDurataAscoltata() {
		return durataAscoltata;
	}

	public void setDurataAscoltata(int durataAscoltata) {
		this.durataAscoltata = durataAscoltata;
	}
}
