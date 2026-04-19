package leiphotos.domain.views;

import leiphotos.domain.core.TrashLibrary;

/**
 * A view over a TrashLibrary that shows all photos in the trash.
 */
public class TrashLibraryView extends ALibraryView {

    /**
     * Creates a new view for the given trash library.
     * Shows all photos in the trash without filtering.
     *
     * @param library the trash library to create a view for
     */
    public TrashLibraryView(TrashLibrary library) {
        super(library, p -> true);
    }
}
