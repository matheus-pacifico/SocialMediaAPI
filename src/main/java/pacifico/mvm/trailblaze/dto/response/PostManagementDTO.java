package pacifico.mvm.trailblaze.dto.response;

import java.util.List;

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

}