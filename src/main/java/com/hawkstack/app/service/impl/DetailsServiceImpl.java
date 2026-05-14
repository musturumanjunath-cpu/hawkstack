package com.hawkstack.app.service.impl;

import java.io.File;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.hawkstack.app.entity.Details;
import com.hawkstack.app.dto.DetailsRequest;
import com.hawkstack.app.repository.DetailsRepository;
import com.hawkstack.app.service.DetailsService;

@Service
public class DetailsServiceImpl implements DetailsService {

    private final DetailsRepository repository;

    public DetailsServiceImpl(DetailsRepository repository) {
        this.repository = repository;
    }

    @Override
    public Details create(DetailsRequest request) throws Exception {

        if (request.getPdf() == null || request.getPdf().isEmpty()) {
            throw new IllegalArgumentException("PDF file is required");
        }
        if (request.getVideo() == null || request.getVideo().isEmpty()) {
            throw new IllegalArgumentException("Video file is required");
        }

        File uploadDir = new File("uploads");
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        String pdfName = request.getPdf().getOriginalFilename();
        String videoName = request.getVideo().getOriginalFilename();

        String pdfPath = "uploads/" + System.currentTimeMillis() + "_" + (pdfName != null ? pdfName : "file.pdf");
        String videoPath = "uploads/" + System.currentTimeMillis() + "_" + (videoName != null ? videoName : "file.mp4");

        request.getPdf().transferTo(new File(pdfPath).getAbsoluteFile());
        request.getVideo().transferTo(new File(videoPath).getAbsoluteFile());

        Details details = Details.builder()
                .name(request.getName())
                .email(request.getEmail())
                .countryCode(request.getCountryCode())
                .phone(request.getPhone())
                .address(request.getAddress())
                .pdfPath(pdfPath)
                .videoPath(videoPath)
                .build();

        return repository.save(details);
    }

    @Override
    public Details save(Details details) {
        return repository.save(details);
    }

    @Override
    public List<Details> getAll() {
        return repository.findAll();
    }

    @Override
    public Details getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Details not found with id: " + id));
    }

    @Override
    public Details update(Long id, Details details) {
        Details existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Details not found"));

        existing.setName(details.getName());
        existing.setEmail(details.getEmail());
        existing.setCountryCode(details.getCountryCode());
        existing.setPhone(details.getPhone());
        existing.setAddress(details.getAddress());

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}