package leiphotos.domain.core;

import leiphotos.domain.facade.IPhoto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public abstract class ATrashLibrary implements TrashLibrary {

    private final List<Photo> photos;

    protected ATrashLibrary() {
        this.photos = new ArrayList<>();
    }

 
    public void addPhoto(Photo photo) {
        if (!photos.contains(photo)) {
            photos.add(photo);
        }
    }

    protected void removePhoto(Photo photo) {
        photos.remove(photo);
    }

    @Override
    public List<IPhoto> getPhotos() {
        if (cleaningTime()) {
            clean();
        }
        return Collections.unmodifiableList(new ArrayList<>(photos));
    }
    protected List<Photo> getTrashedPhotos() {
        return Collections.unmodifiableList(photos);
    }

    protected abstract boolean cleaningTime();

    protected abstract void clean();
}
