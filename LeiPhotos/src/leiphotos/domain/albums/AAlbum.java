package leiphotos.domain.albums;

import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.core.events.PhotoRemovedLibraryEvent;
import leiphotos.domain.facade.IPhoto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


public abstract class AAlbum implements IAlbum {

    private final String name;
    private final MainLibrary library;
    private final Set<IPhoto> photos;

    
    protected AAlbum(String name, MainLibrary library) {
        this.name    = name;
        this.library = library;
        this.photos  = new HashSet<>();
        library.registerListener(this);
    }

    
    @Override
    public void processEvent(PhotoLibraryEvent e) {
        if (e instanceof PhotoRemovedLibraryEvent) {
            photos.remove(e.getPhoto());
        }
    }

    
    @Override
    public boolean addPhotos(Set<IPhoto> photosToAdd) {
        boolean changed = false;
        for (IPhoto photo : photosToAdd) {
            if (library.getPhotos().contains(photo)) {
                changed |= photos.add(photo);
            }
        }
        return changed;
    }

   
    @Override
    public boolean removePhotos(Set<IPhoto> photosToRemove) {
        return photos.removeAll(photosToRemove);
    }

    @Override
    public List<IPhoto> getPhotos() {
        return Collections.unmodifiableList(new ArrayList<>(photos));
    }

    @Override
    public int numberOfPhotos() {
        return photos.size();
    }

    @Override
    public String getName() {
        return name;
    }

    /**
     * Returns the library associated with this album.
     */
    protected MainLibrary getLibrary() {
        return library;
    }

    @Override
    public String toString() {
        return "***** Album " + name + ": " + photos.size() + " photos *****";
    }
}