package pacifico.mvm.trailblaze.model.ids;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class SavedPostId implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Column(name = "saved_by_id", nullable = false)
	private Long savedByUserId;

	@Column(name = "post_id", nullable = false)
	private Long postId;
	
	public SavedPostId() {
		
	}

	public SavedPostId(Long savedByUserId, Long postId) {
		this.savedByUserId = savedByUserId;
		this.postId = postId;
	}

	public Long getSavedByUserId() {
		return savedByUserId;
	}

	public void setSavedByUserId(Long savedByUserId) {
		this.savedByUserId = savedByUserId;
	}

	public Long getPostId() {
		return postId;
	}

	public void setPostId(Long postId) {
		this.postId = postId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(savedByUserId, postId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SavedPostId other = (SavedPostId) obj;
		return Objects.equals(savedByUserId, other.savedByUserId) && Objects.equals(postId, other.postId);
	}

}
