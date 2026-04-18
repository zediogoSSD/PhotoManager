package leiphotos.domain.metadatareader;

import leiphotos.services.JavaXTJpegMetadataReader;

import java.io.File;
import java.io.FileNotFoundException;

public enum JpegMetadataReaderFactory {
    INSTANCE;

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