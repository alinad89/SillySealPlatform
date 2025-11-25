package be.kdg.sillysealplatform.developer.ports.out.media;

import java.io.InputStream;

public interface ImageStoragePort {
    String store(InputStream data, String originalFilename, String contentType, long length);
}
