package leiphotos.domain.views;

import leiphotos.domain.core.TrashLibrary;

public class TrashLibraryView extends ALibraryView {

    public TrashLibraryView(TrashLibrary library) {
        super(library, p -> true);
    }
}
