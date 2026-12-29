package pacifico.mvm.trailblaze.model.ids;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class SavedPlaceId implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Column(name = "saved_by_id", nullable = false)
	private Long savedByUserId;

	@Column(name = "place_id", nullable = false)
	private Long placeId;
	
	public SavedPlaceId() {
		
	}

	public SavedPlaceId(Long savedByUserId, Long placeId) {
		this.savedByUserId = savedByUserId;
		this.placeId = placeId;
	}

	public Long getSavedByUserId() {
		return savedByUserId;
	}

	public void setSavedByUserId(Long savedByUserId) {
		this.savedByUserId = savedByUserId;
	}

	public Long getPlaceId() {
		return placeId;
	}

	public void setPlaceId(Long placeId) {
		this.placeId = placeId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(savedByUserId, placeId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SavedPlaceId other = (SavedPlaceId) obj;
		return Objects.equals(savedByUserId, other.savedByUserId) && Objects.equals(placeId, other.placeId);
	}

}
