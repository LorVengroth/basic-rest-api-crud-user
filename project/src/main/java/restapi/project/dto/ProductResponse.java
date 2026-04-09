package restapi.project.dto;

import java.math.BigDecimal;

public record ProductResponse(
        String code,
        String name,
        String description,
        BigDecimal price,
        String picture,
        Boolean isAvailable,
        String categoryName
) {
}
