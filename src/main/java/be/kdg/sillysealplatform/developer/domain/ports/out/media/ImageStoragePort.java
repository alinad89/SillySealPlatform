package be.kdg.sillysealplatform.developer.domain.ports.out.media;

import java.io.InputStream;

public interface ImageStoragePort {
    String store(InputStream data, String originalFilename, String contentType, long length);
}
