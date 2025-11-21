package be.kdg.sillysealplatform.developer.adapters.out.media;

import be.kdg.sillysealplatform.developer.domain.ports.out.media.ImageStoragePort;
import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Map;

public class CloudinaryImageStorage implements ImageStoragePort {

    private final Cloudinary cloudinary;
    private final String folder;

    public CloudinaryImageStorage(Cloudinary cloudinary, String folder) {
        this.cloudinary = cloudinary;
        this.folder = folder;
    }

    public String store(InputStream data, String originalFilename, String contentType, long length) {
        try {
            byte[] bytes = data.readAllBytes();
            Map<?, ?> opts = ObjectUtils.asMap(new Object[]{"resource_type", "image", "folder", this.folder, "unique_filename", true});
            Map res = this.cloudinary.uploader().upload(bytes, opts);
            return (String)res.get("secure_url");
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (Exception e) {
            throw new RuntimeException("Cloudinary upload failed", e);
        }
    }
}
