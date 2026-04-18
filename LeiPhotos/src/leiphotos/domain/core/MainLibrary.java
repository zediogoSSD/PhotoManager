package leiphotos.domain.core;

import domain.core.events.PhotoAddedLibraryEvent;
import domain.core.events.PhotoChangedLibraryEvent;
import domain.core.events.PhotoRemovedLibraryEvent;
import domain.facade.IPhoto;
import utils.AbsSubject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class MainLibrary extends AbsSubject implements Library {
    private final List<Photo> photos;

    public MainLibrary() {
        this.photos = new ArrayList<>();
    }

   
    public boolean addPhoto(Photo photo) {
        if (!photos.contains(photo)) {
            photos.add(photo);
            emitEvent(new PhotoAddedLibraryEvent(photo, photo));
            return true;
        }
        return false;
    }

    
    public boolean removePhoto(Photo photo) {
        if (photos.remove(photo)) {
            emitEvent(new PhotoRemovedLibraryEvent(this, photo));
            return true;
        }
        return false;
    }

    
    public void setFavourite(Photo photo, boolean favourite) {
        if (photos.contains(photo)) {
            photo.setFavourite(favourite);
            emitEvent(new PhotoChangedLibraryEvent(this, photo));
        }
    }

    
    public boolean hasPhoto(IPhoto photo) {
        return photos.contains(photo);
    }

    @Override
    public List<IPhoto> getPhotos() {
        return Collections.unmodifiableList(new ArrayList<>(photos));
    }
    public
    @Override
    public int numberOfPhotos() {
        return photos.size();
    }
}
