package leiphotos.domain.core;

import leiphotos.domain.core.events.PhotoAddedLibraryEvent;
import leiphotos.domain.core.events.PhotoChangedLibraryEvent;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.core.events.PhotoRemovedLibraryEvent;
import leiphotos.domain.facade.IPhoto;
import leiphotos.utils.AbsSubject;

import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashSet;

/**
 * Represents the main photo library in the LEIPhotos application.
 * Notifies observers when photos are added, removed or changed.
 * Extends AbsSubject to support the Observer pattern.
 */
public class MainLibrary extends AbsSubject<PhotoLibraryEvent> implements Library {

    private final Collection<IPhoto> photos = new LinkedHashSet<>();

    @Override
    public int getNumberOfPhotos() {
        return photos.size();
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        if (photos.add(photo)) {
            emitEvent(new PhotoAddedLibraryEvent(photo, this));
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        if (photos.remove(photo)) {
            emitEvent(new PhotoRemovedLibraryEvent(photo, this));
            return true;
        }
        return false;
    }

    public boolean photoChanged(IPhoto photo) {
        if (photos.contains(photo)) {
            emitEvent(new PhotoChangedLibraryEvent(photo, this));
            return true;
        }
        return false;
    }

    @Override
    public Collection<IPhoto> getPhotos() {
        return photos;
    }

    @Override
    public Collection<IPhoto> getMatches(String regexp) {
        return photos.stream().filter(p -> p.matches(regexp)).toList();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("***** MAIN PHOTO LIBRARY: ").append(photos.size()).append(" photos *****\n");
        photos.stream()
                .sorted(Comparator.comparing(p -> p.file().getPath()))
                .forEach(p -> sb.append(p).append("\n"));
        return sb.toString();
    }
}