package pacifico.mvm.trailblaze.model.ids;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class ReactionReviewId implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Column(name = "user_id", nullable = false)
    private long userId;

    @Column(name = "rate_id", nullable = false)
    private long reviewId;
	
	public ReactionReviewId() {
			
	}

	public ReactionReviewId(long userId, long reviewId) {
		this.userId = userId;
		this.reviewId = reviewId;
	}

	public long getUserId() {
		return userId;
	}

	public void setUserId(long userId) {
		this.userId = userId;
	}

	public long getReviewId() {
		return reviewId;
	}

	public void setReviewId(long reviewId) {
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
		return userId == other.userId && reviewId == other.reviewId;
	}

}
