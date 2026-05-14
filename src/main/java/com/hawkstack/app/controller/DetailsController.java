package com.hawkstack.app.controller;

import com.hawkstack.app.dto.DetailsRequest;
import com.hawkstack.app.entity.Details;
import com.hawkstack.app.service.DetailsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/details")
public class DetailsController {

    private final DetailsService service;

    public DetailsController(DetailsService service) {
        this.service = service;
    }

    @PostMapping(consumes = "application/json")
    public Details createFromJson(@RequestBody Details details) {
        return service.save(details);
    }

    @PostMapping(consumes = "multipart/form-data")
    public Details create(@ModelAttribute DetailsRequest request) throws Exception {
        return service.create(request);
    }

    @GetMapping
    public List<Details> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Details getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Details update(@PathVariable Long id,
                          @RequestBody Details details) {
        return service.update(id, details);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }
}