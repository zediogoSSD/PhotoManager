package leiphotos.domain.core;

import java.time.LocalDateTime;
import java.util.Optional;
import leiphotos.utils.RegExpMatchable;

/**
 * Represents the metadata of a photo, including its GPS location,
 * capture date, camera model and manufacturer.
 * Implements RegExpMatchable to support searching by camera,
 * manufacturer or location description.
 *
 * @param location the optional GPS location of the photo
 * @param date the date and time the photo was captured
 * @param camera the camera model used to take the photo
 * @param manufacturer the manufacturer of the camera
 */
public record PhotoMetadata(Optional<GPSLocation> location, LocalDateTime date, String camera, String manufacturer)
        implements RegExpMatchable {

    /**
     * Checks if the camera, manufacturer or location description
     * matches the given regular expression.
     *
     * @param regex the regular expression to match against
     * @return true if any field matches, false otherwise
     */
    @Override
    public boolean matches(String regex) {
        return (camera != null && camera.matches(regex)) ||
                (manufacturer != null && manufacturer.matches(regex)) ||
                (location.isPresent() && location.get().matches(regex));
    }
}