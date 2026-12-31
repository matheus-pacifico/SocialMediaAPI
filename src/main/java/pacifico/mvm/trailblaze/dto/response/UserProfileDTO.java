package pacifico.mvm.trailblaze.dto.response;

public record UserProfileDTO(
    Long id,
    String photoPath,
    String name,
    String username,
    String bio,
    boolean isPublic,
    int postCount,
    Long followerCount,
    Long followingCount
) {}