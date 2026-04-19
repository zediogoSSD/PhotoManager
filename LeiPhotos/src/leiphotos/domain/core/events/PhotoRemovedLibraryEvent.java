package leiphotos.domain.core.events;
import leiphotos.domain.core.Library;
import leiphotos.domain.facade.IPhoto;

/**
 * Event fired when a photo is removed from a library.
 */
public class PhotoRemovedLibraryEvent extends PhotoLibraryEvent {

    /**
     * Creates a new PhotoRemovedLibraryEvent.
     *
     * @param photo the photo that was removed
     * @param lib the library from which the photo was removed
     */
    public PhotoRemovedLibraryEvent(IPhoto photo, Library lib) {
        super(photo, lib);
    }
}