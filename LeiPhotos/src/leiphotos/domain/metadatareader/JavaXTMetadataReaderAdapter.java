package leiphotos.domain.metadatareader;

import leiphotos.services.JavaXTJpegMetadataReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Adapter that implements JpegMetadataReader by wrapping
 * the external service JavaXTJpegMetadataReader.
 * Converts the external service's interface to the domain interface,
 * including date format conversion and exception handling.
 */
public class JavaXTMetadataReaderAdapter implements JpegMetadataReader{

    private final JavaXTJpegMetadataReader reader;

    /**
     * Creates a new adapter wrapping the given external reader.
     *
     * @param reader the external metadata reader to wrap
     */
    public JavaXTMetadataReaderAdapter(JavaXTJpegMetadataReader reader) {
        this.reader = reader;
    }

    @Override
    public String getCamera() { return reader.getCamera(); }

    @Override
    public String getManufacturer() { return reader.getManufacturer(); }


    @Override
    //Confirmar se esta função está correta
    public LocalDateTime getDate() {
        try {
            String date = reader.getDate();
            return LocalDateTime.parse(date, DateTimeFormatter.ofPattern("dd:MM:yyyy HH:mm:ss"));
        } catch (Exception e) {
            return LocalDateTime.of(1970, 1, 1, 0, 0);
        }
    }

    @Override
    public String getAperture() { return reader.getAperture(); }

    @Override
    public double[] getGpsLocation() { return reader.getGPS(); }
}