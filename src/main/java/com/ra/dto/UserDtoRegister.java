package com.ra.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDtoRegister {
    @NotBlank(message = "không được đẻ trống")
    private String userName;
    @NotBlank(message="Không được để trống")
    @Min(value = 8,message = "password không được dưới 8 ký tự")
    private String passWord;
    @NotBlank(message="Không được để trống")
    @Email(message = "Phải đúng định dạng email")
    private String email;
    @NotBlank(message = "Ảnh không được để trống")
    private MultipartFile avatar;


}
