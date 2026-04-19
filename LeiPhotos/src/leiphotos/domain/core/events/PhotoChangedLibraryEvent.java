package leiphotos.domain.core.events;
import leiphotos.domain.core.Library;
import leiphotos.domain.facade.IPhoto;

/**
 * Event fired when a photo in a library is changed,
 * for example when its favourite status is toggled.
 */
public class PhotoChangedLibraryEvent extends PhotoLibraryEvent {

    /**
     * Creates a new PhotoChangedLibraryEvent.
     *
     * @param photo the photo that was changed
     * @param lib the library in which the photo was changed
     */
    public PhotoChangedLibraryEvent(IPhoto photo, Library lib) {
        super(photo, lib);
    }
}