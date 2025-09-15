package co.com.pragma.model.dto;

public record PaginationParams(
        int page,
        int limit
) {
    public int offset() {
        return (page - 1) * limit;
    }
    public int limit() {
        return limit;
    }
}
