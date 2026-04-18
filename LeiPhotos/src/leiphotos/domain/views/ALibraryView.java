package leiphotos.domain.views;

import leiphotos.domain.core.Library;
import leiphotos.domain.facade.IPhoto;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public abstract class ALibraryView implements ILibraryView {

    private final Library library;
    private final Predicate<IPhoto> filter;
    private Comparator<IPhoto> comparator;

    public ALibraryView(Library library, Predicate<IPhoto> filter) {
        this.library = library;
        this.filter = filter;
        this.comparator = Comparator.comparingLong(IPhoto::size);
    }

    @Override
    public void setComparator(Comparator<IPhoto> c) {
        if(c != null)
            this.comparator = c;
    }

     @Override
    public int numberOfPhotos() {
        return (int) library.getPhotos().stream().filter(filter).count();
    }

     @Override
    public List<IPhoto> getPhotos() {
        return library.getPhotos().stream().filter(filter).sorted(comparator).toList();
    }

     @Override
    public List<IPhoto> getMatches(String regexp) {
        return library.getPhotos().stream().filter(filter).filter(p -> p.matches(regexp)).sorted(comparator).toList();
    }

}
