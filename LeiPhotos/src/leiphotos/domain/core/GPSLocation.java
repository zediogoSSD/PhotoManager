package leiphotos.domain.core;

import leiphotos.domain.facade.GPSCoordinates;
import leiphotos.utils.RegExpMatchable;


/**
 * Represents a GPS location with coordinates and a description.
 * Implements GPSCoordinates to expose latitude and longitude,
 * and RegExpMatchable to support searching by description.
 *
 * @param latitude the latitude coordinate
 * @param longitude the longitude coordinate
 * @param description a textual description of the location
 */
public record GPSLocation(double latitude, double longitude, String description)
        implements GPSCoordinates, RegExpMatchable {

    /**
     * Checks if the description matches the given regular expression.
     *
     * @param regex the regular expression to match against
     * @return true if the description matches, false otherwise
     */
    @Override
    public boolean matches(String regex) {
        return description != null && description.matches(regex);
    }
}