package it.univaq.disim.oop.univaqsound.business.impl;

import it.univaq.disim.oop.univaqsound.business.BusinessException;
import it.univaq.disim.oop.univaqsound.model.Album;
import it.univaq.disim.oop.univaqsound.model.Artista;
import it.univaq.disim.oop.univaqsound.model.ArtistaGruppo;
import it.univaq.disim.oop.univaqsound.model.ArtistaSolista;
import it.univaq.disim.oop.univaqsound.model.Brano;
import it.univaq.disim.oop.univaqsound.model.Catalogo;
import it.univaq.disim.oop.univaqsound.model.GenereMusicale;
import it.univaq.disim.oop.univaqsound.model.Playlist;
import it.univaq.disim.oop.univaqsound.model.Utente;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ArchivioDati implements Serializable {

	private static final String FILE_DATI = "dati/archivio.dat";
	private static final String FILE_LOG = "dati/operazioni.log";

	private Catalogo<Artista> catalogoArtisti = new Catalogo<>();
	private Catalogo<Album> catalogoAlbum = new Catalogo<>();
	private Catalogo<Brano> catalogoBrani = new Catalogo<>();
	private List<Utente> utenti = new ArrayList<>();
	private int contatoreId = 100;

	private static ArchivioDati instance;

	private ArchivioDati() {
	}

	// se esiste gia' il file dati/archivio.dat lo carica, altrimenti mette dati di prova
	public static ArchivioDati getInstance() {
		if (instance == null) {
			instance = new ArchivioDati();
			File f = new File(FILE_DATI);
			if (f.exists()) {
				try {
					instance.caricaDaFile();
				} catch (BusinessException e) {
					instance.popolaDatiIniziali();
				}
			} else {
				instance.popolaDatiIniziali();
			}
		}
		return instance;
	}

	public int nuovoId() {
		contatoreId++;
		return contatoreId;
	}

	public Catalogo<Artista> getCatalogoArtisti() {
		return catalogoArtisti;
	}

	public Catalogo<Album> getCatalogoAlbum() {
		return catalogoAlbum;
	}

	public Catalogo<Brano> getCatalogoBrani() {
		return catalogoBrani;
	}

	public List<Utente> getUtenti() {
		return utenti;
	}

	// salva tutti i cataloghi e gli utenti in formato binario
	public void salvaSuFile() throws BusinessException {
		try {
			File cartella = new File("dati");
			if (!cartella.exists())
				cartella.mkdirs();

			FileOutputStream fos = new FileOutputStream(FILE_DATI);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(this.catalogoArtisti);
			oos.writeObject(this.catalogoAlbum);
			oos.writeObject(this.catalogoBrani);
			oos.writeObject(this.utenti);
			oos.writeInt(this.contatoreId);
			oos.close();

			scriviLog("Salvataggio stato su file " + FILE_DATI);
		} catch (IOException e) {
			throw new BusinessException("Impossibile salvare i dati su file.");
		}
	}

	// ricarica lo stato salvato in precedenza nello stesso ordine della scrittura
	@SuppressWarnings("unchecked")
	public void caricaDaFile() throws BusinessException {
		File f = new File(FILE_DATI);
		if (!f.exists())
			throw new BusinessException("File di salvataggio non trovato.");

		try {
			FileInputStream fis = new FileInputStream(f);
			ObjectInputStream ois = new ObjectInputStream(fis);
			this.catalogoArtisti = (Catalogo<Artista>) ois.readObject();
			this.catalogoAlbum = (Catalogo<Album>) ois.readObject();
			this.catalogoBrani = (Catalogo<Brano>) ois.readObject();
			this.utenti = (List<Utente>) ois.readObject();
			this.contatoreId = ois.readInt();
			ois.close();

			scriviLog("Caricamento stato da file " + FILE_DATI);
		} catch (IOException | ClassNotFoundException e) {
			throw new BusinessException("Errore nel caricamento del file.");
		}
	}

	// aggiunge una riga in fondo al file di log con data e ora
	public void scriviLog(String operazione) {
		try {
			File cartella = new File("dati");
			if (!cartella.exists())
				cartella.mkdirs();

			FileWriter fw = new FileWriter(FILE_LOG, true);
			BufferedWriter bw = new BufferedWriter(fw);
			PrintWriter out = new PrintWriter(bw);
			String ora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
			out.println("[" + ora + "] " + operazione);
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void popolaDatiIniziali() {
		Utente u1 = new Utente(1, "mario", "mario", "Mario", "Rossi", "mario.rossi@student.univaq.it",
				LocalDate.of(2002, 5, 15));
		u1.getPreferenzeMusicali().add(GenereMusicale.ROCK);
		u1.getPreferenzeMusicali().add(GenereMusicale.POP);

		Utente u2 = new Utente(2, "admin", "admin", "Giulia", "Bianchi", "giulia.bianchi@univaq.it",
				LocalDate.of(2001, 10, 20));
		u2.getPreferenzeMusicali().add(GenereMusicale.JAZZ);

		utenti.add(u1);
		utenti.add(u2);

		ArtistaSolista freddie = new ArtistaSolista(10, "Freddie Mercury", "Cantante e compositore",
				GenereMusicale.ROCK, "Farrokh", "Bulsara");
		ArtistaGruppo queen = new ArtistaGruppo(11, "Queen", "Band rock britannica", GenereMusicale.ROCK);
		queen.aggiungiComponente(freddie);

		ArtistaSolista adele = new ArtistaSolista(12, "Adele", "Cantautrice pop britannica", GenereMusicale.POP,
				"Adele", "Adkins");
		ArtistaSolista miles = new ArtistaSolista(13, "Miles Davis", "Trombettista jazz", GenereMusicale.JAZZ, "Miles",
				"Davis");
		ArtistaGruppo daftPunk = new ArtistaGruppo(14, "Daft Punk", "Duo musica elettronica",
				GenereMusicale.ELETTRONICA);

		catalogoArtisti.aggiungi(freddie.getId(), freddie);
		catalogoArtisti.aggiungi(queen.getId(), queen);
		catalogoArtisti.aggiungi(adele.getId(), adele);
		catalogoArtisti.aggiungi(miles.getId(), miles);
		catalogoArtisti.aggiungi(daftPunk.getId(), daftPunk);

		Album aNightAtTheOpera = new Album(20, "A Night at the Opera", 1975, GenereMusicale.ROCK, "opera.jpg", queen);
		queen.aggiungiAlbum(aNightAtTheOpera);

		Album album21 = new Album(21, "21", 2011, GenereMusicale.POP, "adele21.jpg", adele);
		adele.aggiungiAlbum(album21);

		Album kindOfBlue = new Album(22, "Kind of Blue", 1959, GenereMusicale.JAZZ, "kindofblue.jpg", miles);
		miles.aggiungiAlbum(kindOfBlue);

		Album discovery = new Album(23, "Discovery", 2001, GenereMusicale.ELETTRONICA, "discovery.jpg", daftPunk);
		daftPunk.aggiungiAlbum(discovery);

		catalogoAlbum.aggiungi(aNightAtTheOpera.getId(), aNightAtTheOpera);
		catalogoAlbum.aggiungi(album21.getId(), album21);
		catalogoAlbum.aggiungi(kindOfBlue.getId(), kindOfBlue);
		catalogoAlbum.aggiungi(discovery.getId(), discovery);

		Brano b1 = new Brano(30, "Bohemian Rhapsody", 354, "Is this the real life?", GenereMusicale.ROCK,
				aNightAtTheOpera);
		b1.setNumeroAscolti(15);
		Brano b2 = new Brano(31, "Love of My Life", 218, "Love of my life...", GenereMusicale.ROCK, aNightAtTheOpera);
		b2.setNumeroAscolti(8);
		aNightAtTheOpera.aggiungiBrano(b1);
		aNightAtTheOpera.aggiungiBrano(b2);

		Brano b3 = new Brano(32, "Rolling in the Deep", 228, "There is a fire...", GenereMusicale.POP, album21);
		b3.setNumeroAscolti(12);
		Brano b4 = new Brano(33, "Someone Like You", 285, "I heard that you...", GenereMusicale.POP, album21);
		b4.setNumeroAscolti(10);
		album21.aggiungiBrano(b3);
		album21.aggiungiBrano(b4);

		Brano b5 = new Brano(34, "So What", 545, "Strumentale", GenereMusicale.JAZZ, kindOfBlue);
		b5.setNumeroAscolti(6);
		Brano b6 = new Brano(35, "Blue in Green", 327, "Strumentale", GenereMusicale.JAZZ, kindOfBlue);
		b6.setNumeroAscolti(4);
		kindOfBlue.aggiungiBrano(b5);
		kindOfBlue.aggiungiBrano(b6);

		Brano b7 = new Brano(36, "One More Time", 320, "One more time...", GenereMusicale.ELETTRONICA, discovery);
		b7.setNumeroAscolti(9);
		discovery.aggiungiBrano(b7);

		catalogoBrani.aggiungi(b1.getId(), b1);
		catalogoBrani.aggiungi(b2.getId(), b2);
		catalogoBrani.aggiungi(b3.getId(), b3);
		catalogoBrani.aggiungi(b4.getId(), b4);
		catalogoBrani.aggiungi(b5.getId(), b5);
		catalogoBrani.aggiungi(b6.getId(), b6);
		catalogoBrani.aggiungi(b7.getId(), b7);

		Playlist p1 = new Playlist(40, "Preferiti Rock", "Playlist personale");
		p1.aggiungiBrano(b1);
		p1.aggiungiBrano(b3);
		u1.getPlaylist().add(p1);
		u1.getCronologia().registraAscolto(b1, 354);
		u1.getCronologia().registraAscolto(b3, 228);

		scriviLog("Inizializzato archivio predefinito");
	}
}
