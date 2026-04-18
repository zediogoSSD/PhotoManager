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

    /**
     * Moves a photo to the trash.
     *
     * @param photo the photo to trash
     */
    public void addPhoto(Photo photo) {
        if (!photos.contains(photo)) {
            photos.add(photo);
        }
    }

    /**
     * Permanently removes a photo from the trash.
     * Called internally by {@link #clean()}.
     *
     * @param photo the photo to remove
     */
    protected void removePhoto(Photo photo) {
        photos.remove(photo);
    }

    /**
     * Returns a read-only snapshot of trashed photos.
     * Before returning, checks whether it is time to clean
     * and runs the clean-up if so.
     */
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
