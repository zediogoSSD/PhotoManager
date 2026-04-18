package leiphotos.domain.core;

import java.time.Instant;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class RecentlyDeletedLibrary extends ATrashLibrary {

    private final Duration retentionPeriod;
    private final Duration checkInterval;
    private Instant lastChecked;

    
    public RecentlyDeletedLibrary(long retentionSeconds, long checkIntervalSeconds) {
        this.retentionPeriod  = Duration.ofSeconds(retentionSeconds);
        this.checkInterval    = Duration.ofSeconds(checkIntervalSeconds);
        this.lastChecked      = Instant.now();
    }

    
    @Override
    protected boolean cleaningTime() {
        return Duration.between(lastChecked, Instant.now())
                       .compareTo(checkInterval) >= 0;
    }

    
    @Override
    protected void clean() {
        Instant now = Instant.now();
        List<Photo> toDelete = new ArrayList<>();

        for (Photo photo : getTrashedPhotos()) {
            Instant deletedAt = photo.getDateAddedToTrash();
            if (Duration.between(deletedAt, now).compareTo(retentionPeriod) >= 0) {
                toDelete.add(photo);
            }
        }

        for (Photo photo : toDelete) {
            removePhoto(photo);
        }

        lastChecked = now;
    }
}