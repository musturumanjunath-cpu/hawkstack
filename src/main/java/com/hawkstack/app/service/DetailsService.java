package com.hawkstack.app.service;

import com.hawkstack.app.dto.DetailsRequest;
import com.hawkstack.app.entity.Details;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DetailsService {

    Details create(DetailsRequest request) throws Exception;

    Details save(Details details);

    List<Details> getAll();

    Details getById(Long id);

    Details update(Long id, Details details);

    void delete(Long id);
}