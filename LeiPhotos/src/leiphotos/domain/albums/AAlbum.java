package leiphotos.domain.albums;

import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.core.events.PhotoRemovedLibraryEvent;
import leiphotos.domain.facade.IPhoto;

import java.util.*;


public abstract class AAlbum implements IAlbum {

    private final String name;
    private final Set<IPhoto> photos;


    protected AAlbum(String name, MainLibrary library) {
        this.name = name;
        this.photos = new LinkedHashSet<>();
        library.registerListener(this);
    }

    @Override
    public int numberOfPhotos() {
        return photos.size();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public List<IPhoto> getPhotos() {
        return List.copyOf(photos);
    }

    @Override
    public boolean addPhotos(Set<IPhoto> photosToAdd) { return photos.addAll(photosToAdd); }

    @Override
    public boolean removePhotos(Set<IPhoto> photosToRemove) {
        return photos.removeAll(photosToRemove);
    }

    @Override
    public void processEvent(PhotoLibraryEvent e) {
        if (e instanceof PhotoRemovedLibraryEvent) {
            photos.remove(e.getPhoto());
        }
    }

    @Override
    public String toString() {
        return "***** Album " + name + ": " + photos.size() + " photos *****";
    }
}