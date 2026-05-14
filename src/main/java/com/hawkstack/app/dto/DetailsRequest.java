package com.hawkstack.app.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetailsRequest {
    private String name;
    private String email;
    private String countryCode;
    private String phone;
    private String address;
    private MultipartFile pdf;
    private MultipartFile video;
}
