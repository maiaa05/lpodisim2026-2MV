package it.univaq.disim.oop.univaqsound.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// contenitore generico usato per artisti, album e brani
public class Catalogo<T extends Ricercabile> implements Serializable {

	private List<T> elementi = new ArrayList<>();
	// mappa di appoggio per cercare velocemente tramite id
	private Map<Integer, T> indicePerId = new HashMap<>();

	public void aggiungi(Integer id, T elemento) {
		if (elemento != null && !elementi.contains(elemento)) {
			elementi.add(elemento);
		}
		if (id != null && elemento != null) {
			indicePerId.put(id, elemento);
		}
	}

	public void rimuovi(Integer id, T elemento) {
		elementi.remove(elemento);
		if (id != null) {
			indicePerId.remove(id);
		}
	}

	public T trovaPerId(Integer id) {
		return indicePerId.get(id);
	}

	public List<T> getElementi() {
		return elementi;
	}

	public List<T> cerca(String testo) {
		if (testo == null || testo.trim().isEmpty()) {
			return new ArrayList<>(elementi);
		}
		return elementi.stream()
				.filter(e -> e.corrisponde(testo))
				.collect(Collectors.toList());
	}

	public List<T> filtra(CriterioFiltro<T> criterio) {
		return elementi.stream()
				.filter(e -> criterio.verifica(e))
				.collect(Collectors.toList());
	}
}
