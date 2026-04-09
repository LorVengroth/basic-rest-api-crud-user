package restapi.project.service;

import restapi.project.dto.CreateProductRequest;
import restapi.project.dto.ProductResponse;

public interface ProductService {

    ProductResponse createNew(CreateProductRequest createProductRequest);
}
