package pacifico.mvm.trailblaze.dto.response;

import java.util.List;

import pacifico.mvm.trailblaze.projection.PostManagementProjection;

public record PostManagementDTO(
    String postCode,
    String caption,
    Integer likeCount,
    Integer commentCount,
    Long createdAt,
    PlaceDTO place,
    ExclusiveTripDTO exclusiveTrip,
    ExclusiveTourDTO exclusiveTour,
    List<MediaDTO> medias
) {

    public record ExclusiveTripDTO(
        Long id,
        String name
    ) {}

    public record ExclusiveTourDTO(
        Long id,
        String name
    ) {}

    public static PostManagementDTO from (PostManagementProjection projection) {
        return new PostManagementDTO(
            projection.getPostCode(),
            projection.getCaption(),
            projection.getLikeCount(),
            projection.getCommentCount(),
            projection.getCreatedAt(),
            new PlaceDTO(projection.getPlaceId(), projection.getPlaceName()),
            projection.getExclusiveTripId() != null ? new ExclusiveTripDTO(projection.getExclusiveTripId(), projection.getExclusiveTripName()) : null,
            projection.getExclusiveTourId() != null ? new ExclusiveTourDTO(projection.getExclusiveTourId(), projection.getExclusiveTourName()) : null,
            projection.getMedias().stream().map(media -> new MediaDTO(null, media)).toList()
        );
    }

}