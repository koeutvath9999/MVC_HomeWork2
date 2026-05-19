package model;

public record UpdateDao(
        String user_name,
        String email,
        String password,
        String profile
) {
}
