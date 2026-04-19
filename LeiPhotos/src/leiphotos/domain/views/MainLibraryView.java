package leiphotos.domain.views;


import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.facade.IPhoto;
import leiphotos.utils.Listener;

import java.util.List;
import java.util.function.Predicate;

/**
 * A view over a MainLibrary that caches sorted photos for performance.
 * Implements Listener to react to library events and invalidate the cache
 * when photos are added, removed or changed.
 */
public class MainLibraryView extends ALibraryView implements Listener<PhotoLibraryEvent> {

    private List<IPhoto> photos;
    private boolean cacheValid;

    /**
     * Creates a new view for the given library with the given filter.
     * Registers itself as a listener of the library.
     *
     * @param library the main library to create a view for
     * @param filter the predicate to filter photos
     */
    public MainLibraryView(MainLibrary library, Predicate<IPhoto> filter) {
        super(library, filter);
        cacheValid = false;
        library.registerListener(this);
    }

    @Override
    public void processEvent(PhotoLibraryEvent photoLibraryEvent) {
            cacheValid = false;
    }

    public List<IPhoto> getPhotos() {
        if(!cacheValid) {
            photos = super.getPhotos();
            cacheValid = true;
        }
        return photos;
    }
}
