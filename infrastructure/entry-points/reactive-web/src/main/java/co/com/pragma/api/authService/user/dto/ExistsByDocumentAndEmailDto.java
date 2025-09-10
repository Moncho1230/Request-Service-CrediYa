package co.com.pragma.api.authService.user.dto;


public record ExistsByDocumentAndEmailDto(
        String document,
        String email
) {}