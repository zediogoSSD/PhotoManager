package leiphotos.domain.views;

import leiphotos.domain.facade.IPhoto;

import java.util.Comparator;
import java.util.List;

public interface ILibraryView {

    void setComparator(Comparator<IPhoto> c);

    int numberOfPhotos();

    List<IPhoto> getPhotos();

    List<IPhoto> getMatches(String regexp);
}
