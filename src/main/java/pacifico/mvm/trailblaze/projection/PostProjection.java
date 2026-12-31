package pacifico.mvm.trailblaze.projection;

import java.util.List;

public interface PostProjection {

	Long getId();
    String getPostCode();
    String getCaption();
    Integer getLikeCount();
    Integer getCommentCount();
    Long getCreatedAt();

    Long getUserId();
    String getUserPhotoPath();
    String getUsername();
    String getUserFullName();

    Long getPlaceId();
    String getPlaceName();

    List<String> getMedias();
    
}
