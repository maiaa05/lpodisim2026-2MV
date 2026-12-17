package it.univaq.disim.oop.univaqsound.business;

import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.Utente;
import java.util.List;

public interface UtenteService {

	Utente autentica(String username, String password) throws BusinessException;

	public void registraAscolto(Utente utente, Brano brano, int durataSecondi);

	public List<Brano> getTop10Brani();

	public List<Artista> getArtistiPiuAscoltati();

	public List<Brano> getSuggerimenti(Utente utente);
}
