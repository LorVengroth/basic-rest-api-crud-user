package restapi.project.service;

import org.springframework.stereotype.Service;
import restapi.project.dto.CreateProductRequest;
import restapi.project.dto.ProductResponse;


@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public ProductResponse createNew(CreateProductRequest createProductRequest) {
        return null;
    }
}
