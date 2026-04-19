package leiphotos.domain.albums;

import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.facade.IPhoto;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Catalog that manages all albums in the LEIPhotos application.
 * Stores albums in a map indexed by name.
 * Implements IAlbumsCatalog to provide album management operations.
 */
public class AlbumsCatalog implements IAlbumsCatalog {

    private final MainLibrary library;
    private final Map<String, IAlbum> albums;

    /**
     * Creates a new AlbumsCatalog associated to the given library.
     *
     * @param library the main library this catalog belongs to
     */
    public AlbumsCatalog(MainLibrary library) {
        this.library = library;
        this.albums  = new LinkedHashMap<>();
    }

    
    @Override
    public boolean createAlbum(String albumName) {
        if (albums.containsKey(albumName)) {
            return false;
        }
        albums.put(albumName, new Album(albumName, library));
        return true;
    }

    
    @Override
    public boolean deleteAlbum(String albumName) {
        return albums.remove(albumName) != null;
    }

    
    @Override
    public boolean containsAlbum(String albumName) {
        return albums.containsKey(albumName);
    }

    
    @Override
    public boolean addPhotos(String albumName, Set<IPhoto> selectedPhotos) {
        IAlbum album = albums.get(albumName);
        if (album == null) {
            return false;
        }
        return album.addPhotos(selectedPhotos);
    }

    
    @Override
    public boolean removePhotos(String albumName, Set<IPhoto> selectedPhotos) {
        IAlbum album = albums.get(albumName);
        if (album == null) {
            return false;
        }
        return album.removePhotos(selectedPhotos);
    }

    
    @Override
    public List<IPhoto> getPhotos(String albumName) {
        IAlbum album = albums.get(albumName);
        if (album == null) {
            return Collections.emptyList();
        }
        return album.getPhotos();
    }

    
    @Override
    public Set<String> getAlbumsNames() {
        return Collections.unmodifiableSet(albums.keySet());
    }
}
