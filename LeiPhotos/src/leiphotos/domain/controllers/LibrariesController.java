package leiphotos.domain.controllers;

import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.PhotoFactory;
import leiphotos.domain.core.TrashLibrary;
import leiphotos.domain.facade.ILibrariesController;
import leiphotos.domain.facade.IPhoto;

import java.util.Optional;
import java.util.Set;

/**
 * Controller for managing libraries in the LEIPhotos application.
 * Handles importing, deleting and searching photos,
 * as well as toggling favourite status and emptying the trash.
 */
public class LibrariesController implements ILibrariesController {

    private final MainLibrary library;
    private final TrashLibrary trash;

    /**
     * Creates a new LibrariesController with the given libraries.
     *
     * @param library the main library
     * @param trash the trash library
     */
    public LibrariesController (MainLibrary library, TrashLibrary trash) {
        this.library = library;
        this.trash = trash;
    }

    @Override
    public Optional<IPhoto> importPhoto(String title, String pathToPhotoFile) {
        try {
            IPhoto photo = PhotoFactory.INSTANCE.createPhoto(title, pathToPhotoFile);
            library.addPhoto(photo);
            return Optional.of(photo);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public void deletePhotos(Set<IPhoto> selectedPhotos) {
        for(IPhoto photo : selectedPhotos) {
            if (library.deletePhoto(photo)) {
                trash.addPhoto(photo);
            }
        }
    }

    @Override
    public void emptyTrash() {
        trash.deleteAll();
    }

    @Override
    public void toggleFavourite(Set<IPhoto> selectedPhotos) {
        for(IPhoto photo : selectedPhotos) {
            photo.toggleFavourite();
            library.photoChanged(photo);
        }
    }

    @Override
    public Iterable<IPhoto> getMatches(String regExp) {
        return library.getMatches(regExp);
    }
}