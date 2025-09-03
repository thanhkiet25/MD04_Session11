package com.ra.service.imp;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.ra.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class UploadServiceImp implements UploadService {
    @Autowired
    private Cloudinary cloudinary;


@Override
    public String upload(MultipartFile file) {
        //1. Lấy tên ảnh
        //Url/Apple.1.jpg
        String originalFileName = file.getOriginalFilename();
        if (originalFileName != null && !originalFileName.isEmpty() && file.getOriginalFilename().contains(".")) {
            //Apple.1
            originalFileName = originalFileName.substring(0, originalFileName.lastIndexOf("."));
        }
        //2. Upload ảnh lên cloudiary với tên lưu trữ là tên ảnh
        Map cloudiaryParam = ObjectUtils.asMap("public_id", originalFileName);
        Map clodiaryResult = null;
        try {
            clodiaryResult = cloudinary.uploader().upload(file.getBytes(), cloudiaryParam);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return clodiaryResult.get("url").toString();
    }
}
