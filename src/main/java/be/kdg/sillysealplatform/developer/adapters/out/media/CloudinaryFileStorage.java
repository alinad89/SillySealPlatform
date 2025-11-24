// be/kdg/sillysealplatform/developer/adapters/out/media/CloudinaryFileStorage.java
package be.kdg.sillysealplatform.developer.adapters.out.media;

import be.kdg.sillysealplatform.developer.domain.ports.out.media.FileStoragePort;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Map;

public class CloudinaryFileStorage implements FileStoragePort {

    private final Cloudinary cloudinary;
    private final String folder;

    public CloudinaryFileStorage(Cloudinary cloudinary, String folder) {
        this.cloudinary = cloudinary;
        this.folder = folder;
    }

    @Override
    public String store(InputStream data, String originalFilename, String contentType, long length) {
        try {
            byte[] bytes = data.readAllBytes();

            Map<String, Object> opts = ObjectUtils.asMap(
                    "resource_type", "raw",        // important: "raw" for non-images
                    "folder", this.folder,
                    "unique_filename", true
            );

            Map<String, Object> res = cloudinary.uploader().upload(bytes, opts);
            return (String) res.get("secure_url");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (Exception e) {
            throw new RuntimeException("Cloudinary file upload failed", e);
        }
    }
}
