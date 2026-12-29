package pacifico.mvm.trailblaze.model.ids;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserFollowsId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "follower_id", nullable = false)
	private Long followerId;

	@Column(name = "followed_id", nullable = false)
	private Long followedId;

	public UserFollowsId() {
		
	}

	public UserFollowsId(Long followerId, Long followedId) {
		this.followerId = followerId;
		this.followedId = followedId;
	}

	public Long getFollowerId() {
		return followerId;
	}

	public void setFollowerId(Long followerId) {
		this.followerId = followerId;
	}

	public Long getFollowedId() {
		return followedId;
	}

	public void setFollowedId(Long followedId) {
		this.followedId = followedId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(followerId, followedId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserFollowsId other = (UserFollowsId) obj;
		return Objects.equals(followerId, other.followerId) && Objects.equals(followedId, other.followedId);
	}

}
