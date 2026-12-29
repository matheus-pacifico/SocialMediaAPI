package pacifico.mvm.trailblaze.model.ids;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class UserPlaceStatusId implements Serializable {

	private static final long serialVersionUID = 1L;

	@Column(name = "user_id", nullable = false)
	private Long userId;

	@Column(name = "place_id", nullable = false)
	private Long placeId;

	public UserPlaceStatusId() {

	}

	public UserPlaceStatusId(Long userId, Long placeId) {
		this.userId = userId;
		this.placeId = placeId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getPlaceId() {
		return placeId;
	}

	public void setPlaceId(Long placeId) {
		this.placeId = placeId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(userId, placeId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UserPlaceStatusId other = (UserPlaceStatusId) obj;
		return Objects.equals(userId, other.userId) && Objects.equals(placeId, other.placeId);
	}

}
