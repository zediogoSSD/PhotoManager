package leiphotos.domain.core;

import leiphotos.domain.facade.IPhoto;
import java.time.LocalDateTime;


public class Photo implements IPhoto, RegExprMatchable{

    public Photo(String title, LocalDateTime date, PhotoMetadata metadata//, patchToFile?) {
        this.title = title;
        this.date = date;
        this.metadata = metadata;
        //toFile?
        this.favourite = false;
    }

    public String title() { return title; }

    public LocalDateTime capturedDate() { return metadata.date; }

    public LocalDateTime capturedDate() { return date; }

    public PhotoMetaData metadata() { return metadata; }

    public boolean isFavourite() { return favourite; }

    public void toggleFavourite() { favourite = !favourite; }

    //public int size() { return }

    public boolean matches(String regexp) {
        this.title.matches(regexp) || metadata.matches(regexp);
    }

