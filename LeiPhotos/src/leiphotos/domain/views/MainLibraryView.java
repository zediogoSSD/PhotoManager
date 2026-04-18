package leiphotos.domain.views;


import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.events.PhotoLibraryEvent;
import leiphotos.domain.facade.IPhoto;
import leiphotos.utils.Listener;

import java.util.List;
import java.util.function.Predicate;

public class MainLibraryView extends ALibraryView implements Listener<PhotoLibraryEvent> {

    private List<IPhoto> photos;
    private boolean cacheValid;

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
