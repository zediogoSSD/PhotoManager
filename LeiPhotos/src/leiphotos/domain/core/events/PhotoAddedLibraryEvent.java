package leiphotos.domain.core.events;
import leiphotos.domain.core.Library;
import leiphotos.domain.facade.IPhoto;

/**
 * Event fired when a photo is added to a library.
 */
public class PhotoAddedLibraryEvent extends PhotoLibraryEvent {

    /**
     * Creates a new PhotoAddedLibraryEvent.
     *
     * @param photo the photo that was added
     * @param lib the library to which the photo was added
     */
    public PhotoAddedLibraryEvent(IPhoto photo , Library lib) {
       super(photo, lib);
    }
}