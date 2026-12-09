package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CronologiaAscolti implements Serializable {

	private List<VoceCronologia> voci = new ArrayList<>();

	public List<VoceCronologia> getVoci() {
		return voci;
	}

	public void setVoci(List<VoceCronologia> voci) {
		this.voci = voci;
	}

	public void registraAscolto(Brano brano, int durataSecondi) {
		if (brano != null && durataSecondi > 0) {
			voci.add(new VoceCronologia(brano, LocalDateTime.now(), durataSecondi));
		}
	}

	public int getTempoTotaleAscolto() {
		return voci.stream().mapToInt(VoceCronologia::getDurataAscoltata).sum();
	}
}
