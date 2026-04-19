package leiphotos.domain.controllers;

import leiphotos.domain.facade.IPhoto;
import leiphotos.domain.facade.IViewsController;
import leiphotos.domain.facade.ViewsType;
import leiphotos.domain.views.IViewsCatalog;

import java.util.Comparator;
import java.util.List;

/**
 * Controller for managing views in the LEIPhotos application.
 * Delegates operations to IViewsCatalog to retrieve and filter photos
 * from different view types.
 */
public class ViewsController implements IViewsController {

    private final IViewsCatalog viewsCatalog;

    /**
     * Creates a new ViewsController with the given views catalog.
     *
     * @param viewsCatalog the catalog of views to manage
     */
    public ViewsController(IViewsCatalog viewsCatalog) {
        this.viewsCatalog = viewsCatalog;
    }

    @Override
    public List<IPhoto> getPhotos(ViewsType viewType) {
        return viewsCatalog.getView(viewType).getPhotos();
    }

    @Override
    public List<IPhoto> getMatches(ViewsType viewType, String regexp) {
        return viewsCatalog.getView(viewType).getMatches(regexp);
    }

    @Override
    public void setSortingCriteria(ViewsType v, Comparator<IPhoto> criteria) {
        viewsCatalog.getView(v).setComparator(criteria);
    }
}