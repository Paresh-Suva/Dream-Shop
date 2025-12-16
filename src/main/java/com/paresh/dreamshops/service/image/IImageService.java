package com.paresh.dreamshops.service.image;

import com.paresh.dreamshops.dto.ImageDto;
import com.paresh.dreamshops.model.Image;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface IImageService {

    Image getImageById(long id);
    void deleteImageById(long id);
    List<ImageDto> saveImages(List<MultipartFile> files, long productId);
    void updateImage(MultipartFile file, long imageId);

}
