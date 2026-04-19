package leiphotos.domain.views;

import leiphotos.domain.core.MainLibrary;
import leiphotos.domain.core.TrashLibrary;
import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.facade.ViewsType;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Catalog of library views, one for each ViewsType.
 * Creates and stores the following views:
 * ALL_MAIN - all photos in the main library
 * ALL_TRASH - all photos in the trash library
 * FAVOURITES - favourite photos in the main library
 * MOST_RECENT - photos captured in the last 12 months
 */
public class ViewsCatalog implements IViewsCatalog {

    private final Map<ViewsType, ILibraryView> views = new HashMap<>();

    /**
     * Creates a new ViewsCatalog with views for the given libraries.
     *
     * @param library the main library
     * @param trash the trash library
     */
    public ViewsCatalog(MainLibrary library, TrashLibrary trash) {
        views.put(ViewsType.ALL_MAIN, new MainLibraryView(library, p -> true));
        views.put(ViewsType.ALL_TRASH, new TrashLibraryView(trash));
        views.put(ViewsType.FAVOURITES, new MainLibraryView(library, IPhoto::isFavourite));
        views.put(ViewsType.MOST_RECENT, new MainLibraryView(library,
                p -> p.capturedDate().isAfter(LocalDateTime.now().minusMonths(12))));
    }

    @Override
    public ILibraryView getView(ViewsType t) {
        return views.get(t);
    }
}