package pacifico.mvm.trailblaze.projection;

import java.util.List;

public interface PostManagementProjection {

    Long getId();
    String getPostCode();
    String getCaption();
    Integer getLikeCount();
    Integer getCommentCount();
    Long getCreatedAt();

    Long getPlaceId();
    String getPlaceName();

    Long getExclusiveTripId();
    String getExclusiveTripName();
    Long getExclusiveTourId();
    String getExclusiveTourName();

    List<String> getMedias();

}
