package leiphotos.domain.albums;

import leiphotos.domain.core.MainLibrary;

/**
 * Represents a normal album of photos in the LEIPhotos application.
 * Extends AAlbum with no additional behaviour.
 */
public class Album extends AAlbum {

    /**
     * Creates a new album with the given name associated to the given library.
     *
     * @param name the name of the album
     * @param library the main library this album belongs to
     */
    public Album(String name, MainLibrary library) {
        super(name, library);
    }
}
