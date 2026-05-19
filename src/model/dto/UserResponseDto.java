package model.dto;

public record UserResponseDto(
        String Uuid,
        String name,
        String email,
        String profile
) {
}
