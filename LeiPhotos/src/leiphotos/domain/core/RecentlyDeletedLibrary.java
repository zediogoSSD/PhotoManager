package leiphotos.domain.core;

import leiphotos.domain.facade.IPhoto;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A trash library that automatically deletes photos after 15 seconds.
 * Checks for photos to delete every 5 seconds when getPhotos() is called.
 * Extends ATrashLibrary implementing the cleaning criteria.
 */
public class RecentlyDeletedLibrary extends ATrashLibrary {

    private final Map<IPhoto, LocalDateTime> deletedPhotos = new LinkedHashMap<>();
    private LocalDateTime lastChecked = LocalDateTime.now();

    public void clean() {
        lastChecked = LocalDateTime.now();
        deletedPhotos.entrySet().removeIf(entry -> {
            if (entry.getValue().plusSeconds(15).isBefore(lastChecked)) {
                photos.remove(entry.getKey());
                return true;
            }
            return false;
        });
    }

    public boolean cleaningTime() {
        if(lastChecked.plusSeconds(5).isBefore(LocalDateTime.now())) {
            return true;
        }
        return false;
    }

    @Override
    public boolean addPhoto(IPhoto photo) {
        if(super.addPhoto(photo)) {
            deletedPhotos.put(photo, LocalDateTime.now());
            return true;
        }
        return false;
    }

    @Override
    public boolean deletePhoto(IPhoto photo) {
        if(super.deletePhoto(photo)) {
            deletedPhotos.remove(photo);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteAll() {
        if(super.deleteAll()) {
            deletedPhotos.clear();
            return true;
        }
        return false;
    }
}