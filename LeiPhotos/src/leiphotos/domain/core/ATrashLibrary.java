package leiphotos.domain.core;

import leiphotos.domain.facade.IPhoto;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Abstract skeleton implementation of TrashLibrary.
 * Defines the structure for trash libraries, leaving the cleaning
 * criteria to be defined by subclasses through clean() and cleaningTime().
 */
public abstract class ATrashLibrary implements TrashLibrary {

    protected final ArrayList<IPhoto> photos = new ArrayList<>();

    public int getNumberOfPhotos() {
        return photos.size();
    }

    public boolean addPhoto(IPhoto photo) {
        if(photos.contains(photo)) {
            return false;
        }
        photos.add(photo);
        return true;
    }

    public boolean deletePhoto(IPhoto photo) {
        if (photos.contains(photo)) {
            photos.remove(photo);
            return true;
        }
        return false;
    }

    public Collection<IPhoto> getMatches(String regexp) {
        return photos.stream().filter(p -> p.matches(regexp)).toList();
    }

    public boolean deleteAll() {
        if(!photos.isEmpty()) {
            photos.clear();
            return true;
        }
        return false;
    }

    public Collection<IPhoto> getPhotos() {
        if(cleaningTime()) {
            clean();
        }
        return photos;
    }

    protected abstract void clean();

    protected abstract boolean cleaningTime();
}
