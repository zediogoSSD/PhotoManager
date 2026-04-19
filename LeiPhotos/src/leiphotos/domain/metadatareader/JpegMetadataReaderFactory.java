package leiphotos.domain.metadatareader;

import leiphotos.services.JavaXTJpegMetadataReader;

import java.io.File;
import java.io.FileNotFoundException;

/**
 * Singleton factory responsible for creating JpegMetadataReader objects.
 * Uses JavaXTMetadataReaderAdapter to wrap the external service.
 */
public enum JpegMetadataReaderFactory {
    INSTANCE;

    /**
     * Creates a JpegMetadataReader for the given file.
     *
     * @param file the JPEG file to read metadata from
     * @return a JpegMetadataReader for the given file
     * @throws FileNotFoundException if the file does not exist
     * @throws JpegMetadataException if the metadata cannot be read
     */
    public JpegMetadataReader createMetadataReader(File file) throws
            JpegMetadataException, java.io.FileNotFoundException {

        if(!file.exists())
            throw new FileNotFoundException("File not found: " + file.getPath());

        try {
            JavaXTJpegMetadataReader serviceReader = new JavaXTJpegMetadataReader(file);
            return new JavaXTMetadataReaderAdapter(serviceReader);
        } catch (Exception e) {
            throw new JpegMetadataException("Could not read metadata from: " + file.getPath(), e);
        }
    }
}