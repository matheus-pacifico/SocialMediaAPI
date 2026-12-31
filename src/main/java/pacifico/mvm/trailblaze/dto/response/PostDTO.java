package pacifico.mvm.trailblaze.dto.response;

import java.util.List;

public record PostDTO(
    String postCode,
    String caption,
    Integer likeCount,
    Integer commentCount,
    Long createdAt,
    PostUserDTO user,
    PostPlaceDTO place,
    List<PostMediaDTO> medias
) {

    record PostUserDTO(
        Long id,
        String username,
        String fullName,
        String photoPath
    ) {}

    record PostPlaceDTO(
        Long id,
        String name
    ) {}

    record PostMediaDTO(
        Long id,
        String path
    ) {}
    
}
