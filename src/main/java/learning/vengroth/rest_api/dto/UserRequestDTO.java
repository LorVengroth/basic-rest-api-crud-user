package learning.vengroth.rest_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequestDTO {

    @NotBlank(message = "Name cannot be empty")
    @Size(min = 3, message = "Name must be at least 3 characters")
    private String name;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Email must be valid")
    private String email;

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void setName(@NotBlank(message = "Name cannot be empty") @Size(min = 3, message = "Name must be at least 3 characters") String name) {
        this.name = name;
    }

    public void setEmail(@NotBlank(message = "Email cannot be empty") @Email(message = "Email must be valid") String email) {
        this.email = email;
    }
}
