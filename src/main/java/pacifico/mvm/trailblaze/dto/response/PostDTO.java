package pacifico.mvm.trailblaze.dto.response;

import java.util.List;

import pacifico.mvm.trailblaze.projection.PostProjection;

public record PostDTO(
    String postCode,
    String caption,
    Integer likeCount,
    Integer commentCount,
    Long createdAt,
    UserDTO user,
    PlaceDTO place,
    List<MediaDTO> medias
) {

    public PostDTO(
        String postCode,
        String caption,
        Integer likeCount,
        Integer commentCount,
        Long createdAt,
        PlaceDTO place,
        List<MediaDTO> medias
    ) {
        this(postCode, caption, likeCount, commentCount, createdAt, null, place, medias);
    }

    public static PostDTO from(PostProjection projection) {
        List<MediaDTO> mediaDTOs = projection.getMedias().stream()
            .map(mediaPath -> new MediaDTO(null, mediaPath))
            .toList();

        return new PostDTO(
            projection.getPostCode(),
            projection.getCaption(),
            projection.getLikeCount(),
            projection.getCommentCount(),
            projection.getCreatedAt(),
            new UserDTO(
                projection.getUserId(),
                projection.getUsername(),
                projection.getUserFullName(),
                projection.getUserPhotoPath()
            ),
            new PlaceDTO(projection.getPlaceId(), projection.getPlaceName()),
            mediaDTOs
        );
    }

}
