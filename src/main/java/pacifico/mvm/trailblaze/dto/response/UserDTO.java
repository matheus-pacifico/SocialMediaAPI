package pacifico.mvm.trailblaze.dto.response;

public record UserDTO(
    Long id,
    String username,
    String name,
    String photoPath,
    Boolean isFollowing
) {

    public UserDTO(
        Long id,
        String username,
        String name,
        String photoPath
    ) {
        this(id, username, name, photoPath, null);
    }
    
}
