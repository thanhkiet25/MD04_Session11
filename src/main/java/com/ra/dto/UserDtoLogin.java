package com.ra.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDtoLogin {
    @NotBlank(message = "không được đẻ trống")
    private String userName;
    @NotBlank(message="Không được để trống")
    @Min(value = 8,message = "password không được dưới 8 ký tự")
    private String passWord;
}
