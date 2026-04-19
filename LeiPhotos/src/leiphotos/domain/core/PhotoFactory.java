package leiphotos.domain.core;

import leiphotos.domain.metadatareader.JpegMetadataException;
import leiphotos.domain.metadatareader.JpegMetadataReader;
import leiphotos.domain.metadatareader.JpegMetadataReaderFactory;

import java.io.File;
import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Singleton factory for creating Photo objects from JPEG files.
 * Uses JpegMetadataReaderFactory to read metadata from the file
 * and creates a Photo with the extracted information.
 */
public enum PhotoFactory {
    INSTANCE;

    /**
     * Creates a Photo from a JPEG file at the given path.
     * Reads the metadata from the file using JpegMetadataReaderFactory
     * and creates a Photo with the extracted information.
     *
     * @param title the title to assign to the photo
     * @param pathToPhotoFile the path to the JPEG file
     * @return a new Photo with the extracted metadata
     * @throws java.io.FileNotFoundException if the file does not exist
     * @throws JpegMetadataException if the metadata cannot be read
     */
    public Photo createPhoto(String title, String pathToPhotoFile)
            throws java.io.FileNotFoundException, JpegMetadataException {

        File file = new File(pathToPhotoFile);

        //vai criar um metadataReader para ler e se houver exceções, o construtor apanha
        JpegMetadataReader metadataReader = JpegMetadataReaderFactory.INSTANCE.createMetadataReader(file);

        String camera = metadataReader.getCamera();
        String manufacturer = metadataReader.getManufacturer();
        LocalDateTime date = metadataReader.getDate();
        double[] gpsLocation = metadataReader.getGpsLocation();
        Optional<GPSLocation> gpsLocationOptional = Optional.empty();

        if (gpsLocation != null && gpsLocation.length == 2)
            gpsLocationOptional = Optional.of(new GPSLocation(gpsLocation[0], gpsLocation[1], ""));

        PhotoMetadata photoMetadata = new PhotoMetadata(gpsLocationOptional, date, camera, manufacturer);

        return new Photo(title, LocalDateTime.now(), photoMetadata, file);
    }
}