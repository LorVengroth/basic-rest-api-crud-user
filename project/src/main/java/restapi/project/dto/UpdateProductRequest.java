package restapi.project.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateProductRequest(
        @NotNull(message = "Status is required")
        Boolean status
) {
}
