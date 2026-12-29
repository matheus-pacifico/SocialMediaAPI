package pacifico.mvm.trailblaze.model.ids;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ReactionReviewId implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "rate_id", nullable = false)
    private Long reviewId;
	
	public ReactionReviewId() {
			
	}

	public ReactionReviewId(Long userId, Long reviewId) {
		this.userId = userId;
		this.reviewId = reviewId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public Long getReviewId() {
		return reviewId;
	}

	public void setReviewId(Long reviewId) {
		this.reviewId = reviewId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(userId, reviewId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReactionReviewId other = (ReactionReviewId) obj;
		return Objects.equals(userId, other.userId) && Objects.equals(reviewId, other.reviewId);
	}

}
