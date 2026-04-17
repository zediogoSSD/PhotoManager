import LocalDateTime;

public class JavaXTMetadataReaderAdapter implements JpegMetadataReader{

    private JavaXTMetadataReaderAdapter metadataReaderAdapter;

    public String getCamera() {
        return metadataReaderAdapter.getCamera();
    }

    public String getManufacter() {
        metadataReaderAdapter.getManufacter();
    }

    public LocalDateTime getDate() {
        metadataReaderAdapter.getDate();
    }

    public String getAperture() {
        metadataReaderAdapter.getAperture();
    }

    public double[] getGpsLocation() {
        metadataReaderAdapter.getGpsLocation();
    }
}