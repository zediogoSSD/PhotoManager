package leiphotos.domain.core;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.domain.facade.IPhoto;
import leiphotos.utils.RegExpMatchable;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Optional;


/**
 * Represents a photo in the LEIPhotos application.
 * Stores the photo's title, metadata, file path, and favourite status.
 * Implements IPhoto to expose photo properties and RegExpMatchable
 * to support searching by title, metadata or filename.
 */
public class Photo implements IPhoto, RegExpMatchable{

    private final String title;
    private final LocalDateTime dateAddedToLib;
    private final PhotoMetadata metadata;
    private final File pathToFile;
    private boolean favourite;

    /**
     * Creates a new Photo with the given title, date, metadata and file.
     *
     * @param title the title of the photo
     * @param dateAddedToLib the date the photo was added to the library
     * @param metadata the metadata of the photo
     * @param pathToFile the file containing the photo
     */
    public Photo(String title, LocalDateTime dateAddedToLib, PhotoMetadata metadata, File pathToFile) {
        this.title = title;
        this.dateAddedToLib = dateAddedToLib;
        this.metadata = metadata;
        this.pathToFile = pathToFile;
        this.favourite = false;
    }

    @Override
    public String title() {
        return title;
    }

    @Override
    public LocalDateTime capturedDate() {
        return metadata.date();
    }

    @Override
    public LocalDateTime addedDate() {
        return dateAddedToLib;
    }

    @Override
    public boolean isFavourite() {
        return favourite;
    }

    @Override
    public void toggleFavourite() {
        favourite = !favourite;
    }

    @Override
    public Optional<? extends GPSCoordinates> getPlace() {
        return metadata.location();
    }

    @Override
    public long size() {
        return pathToFile.length();
    }

    @Override
    public File file() {
        return pathToFile;
    }

    @Override
    public boolean matches(String regexp) {
        return title.matches(regexp) || metadata.matches(regexp) || pathToFile.getName().matches(regexp);
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Photo other)) return false;
        return pathToFile.equals(other.pathToFile);
    }

    @Override
    public int hashCode() {
        return pathToFile.hashCode();
    }
}

