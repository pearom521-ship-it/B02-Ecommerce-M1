    package kh.edu.istad.Ecommerce.dto;

    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.Size;

    public record UserCreateRequest(

        @NotBlank
        @Size(min = 5 , max = 5)
        String username,
        @NotBlank
        @Size
        String password,
        @NotBlank
        @Size
        String fullName
) {
}
