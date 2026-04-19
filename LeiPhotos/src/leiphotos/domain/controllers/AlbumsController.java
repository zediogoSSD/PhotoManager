package leiphotos.domain.controllers;

import leiphotos.domain.albums.IAlbumsCatalog;
import leiphotos.domain.facade.IAlbumsController;
import leiphotos.domain.facade.IPhoto;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Controller for managing albums in the LEIPhotos application.
 * Delegates operations to IAlbumsCatalog and keeps track of
 * the currently selected album.
 */
public class AlbumsController implements IAlbumsController {

    private final IAlbumsCatalog albumsCatalog;
    private Optional<String> selectedAlbum;

    /**
     * Creates a new AlbumsController with the given catalog.
     * No album is selected initially.
     *
     * @param albumsCatalog the catalog of albums to manage
     */
    public AlbumsController(IAlbumsCatalog albumsCatalog) {
        this.albumsCatalog = albumsCatalog;
        this.selectedAlbum = Optional.empty();
    }

    @Override
    public boolean createAlbum(String name) {
        return albumsCatalog.createAlbum(name);
    }

    @Override
    public void removeAlbum() {
        if(selectedAlbum.isPresent()) {
            albumsCatalog.deleteAlbum(selectedAlbum.get());
            selectedAlbum = Optional.empty();
        }
    }

    @Override
    public void selectAlbum(String name) {
        if (albumsCatalog.containsAlbum(name))
            selectedAlbum = Optional.of(name);
    }

    @Override
    public void addPhotos(Set<IPhoto> selectedPhotos) {
        if(selectedAlbum.isPresent()) {
            albumsCatalog.addPhotos(selectedAlbum.get(), selectedPhotos);
        }
    }

    @Override
    public void removePhotos(Set<IPhoto> selectedPhotos) {
        if(selectedAlbum.isPresent()) {
            albumsCatalog.removePhotos(selectedAlbum.get(), selectedPhotos);
        }
    }

    @Override
    public List<IPhoto> getPhotos() {
        if (selectedAlbum.isPresent()) {
            return albumsCatalog.getPhotos(selectedAlbum.get());
        }
        return List.of();
    }

    @Override
    public Optional<String> getSelectedAlbum() {
        return selectedAlbum;
    }

    @Override
    public boolean createSmartAlbum(String name, Predicate<IPhoto> criteria) {
        return false;
    }

    @Override
    public Set<String> getAlbumNames() {
        return albumsCatalog.getAlbumsNames();
    }
}