package it.univaq.disim.oop.univaqsound.business;

import it.univaq.disim.oop.univaqsound.model.Album;
import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.GenereMusicale;
import java.util.List;

/*
 * Operazioni principali sul catalogo (artisti, album, brani e salvataggio su file)
 */
public interface CatalogoService {

	public List<Artista> getTuttiArtisti();

	void salvaArtista(Artista artista) throws BusinessException;

	void eliminaArtista(Artista artista) throws BusinessException;

	public List<Album> getTuttiAlbum();

	void salvaAlbum(Album album) throws BusinessException;

	void eliminaAlbum(Album album) throws BusinessException;

	public List<Brano> getTuttiBrani();

	void salvaBrano(Brano brano) throws BusinessException;

	void eliminaBrano(Brano brano) throws BusinessException;

	public List<Brano> cercaBrani(String testo, GenereMusicale genere, Integer anno, Integer durataMax, String criterioOrdine);

	void salvaDatiSuFile() throws BusinessException;

	void caricaDatiDaFile() throws BusinessException;
}
