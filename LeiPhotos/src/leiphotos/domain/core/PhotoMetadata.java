package leiphotos.domain.core;

import java.time.LocalDateTime;
import java.util.Optional;
import leiphotos.utils.RegExpMatchable;

public record PhotoMetadata(Optional<GPSLocation> location, LocalDateTime date, String camera, String manufacturer)
        implements RegExpMatchable {

    @Override
    public boolean matches(String regex) {
        return (camera != null && camera.matches(regex)) ||
                (manufacturer != null && manufacturer.matches(regex)) ||
                (location.isPresent() && location.get().matches(regex));
    }
}