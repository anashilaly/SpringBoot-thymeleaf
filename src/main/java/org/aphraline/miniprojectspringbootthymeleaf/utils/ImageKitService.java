package org.aphraline.miniprojectspringbootthymeleaf.utils;

import io.imagekit.sdk.ImageKit;
import io.imagekit.sdk.config.Configuration;
import io.imagekit.sdk.models.FileCreateRequest;
import io.imagekit.sdk.models.results.Result;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class ImageKitService {

    @Value("${imagekit.publicKey}")
    private String publicKey;

    @Value("${imagekit.privateKey}")
    private String privateKey;

    @Value("${imagekit.urlEndpoint}")
    private String urlEndpoint;

    private ImageKit imageKit;

    private ImageKit getClient() {
        if (imageKit == null) {
            Configuration config = new Configuration();
            config.setPublicKey(publicKey);
            config.setPrivateKey(privateKey);
            config.setUrlEndpoint(urlEndpoint);

            imageKit = ImageKit.getInstance();
            imageKit.setConfig(config);
        }
        return imageKit;
    }

    public String uploadImage(MultipartFile file) throws IOException {
        try {
            byte[] fileBytes = file.getBytes();

            FileCreateRequest request =
                    new FileCreateRequest(fileBytes, file.getOriginalFilename());

            request.setUseUniqueFileName(true);
            request.setFolder("/productsAphraline");

            Result result = getClient().upload(request);

            if (result == null || result.getUrl() == null) {
                throw new IOException("ImageKit upload failed (no URL)");
            }

            return result.getUrl();

        } catch (Exception e) {
            throw new IOException("Image upload failed: " + e.getMessage(), e);
        }
    }
}
