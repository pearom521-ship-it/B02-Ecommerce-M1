    package kh.edu.istad.Ecommerce.dto;

public record UserCreateRequest(
        String username,
        String password,
        String fullName
) {
}
