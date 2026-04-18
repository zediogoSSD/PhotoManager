package leiphotos.domain.metadatareader;

import leiphotos.services.JavaXTJpegMetadataReader;
import java.time.LocalDateTime;

public class JavaXTMetadataReaderAdapter implements JpegMetadataReader{

    private final JavaXTJpegMetadataReader reader;

    public JavaXTMetadataReaderAdapter(JavaXTJpegMetadataReader reader) {
        this.reader = reader;
    }

    @Override
    public String getCamera() { return reader.getCamera(); }

    @Override
    public String getManufacturer() { return reader.getManufacturer(); }

    @Override
    public LocalDateTime getDate() { return reader.getDate(); }

    @Override
    public String getAperture() { return reader.getAperture(); }

    @Override
    public double[] getGpsLocation() { return reader.getGpsLocation(); }
}