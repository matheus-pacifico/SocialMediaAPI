package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import pacifico.mvm.trailblaze.model.ids.ReactionReviewId;

@Entity
public class ReactionReview implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@EmbeddedId
	private ReactionReviewId id;

	@ManyToOne
	@MapsId("reviewId")
	@JoinColumn(name = "rate_id")
	private Review review;

	@JsonIgnore
	@ManyToOne
	@MapsId("userId")
	@JoinColumn(name = "user_id")
	private User user;

	@Column(length = 7)
	@Enumerated(EnumType.STRING)
	private React react;

	public ReactionReview() {

	}

	public ReactionReview(ReactionReviewId id, Review review, User user, React react) {
		this.id = id;
		this.review = review;
		this.user = user;
		this.react = react;
	}

	public ReactionReviewId getId() {
		return id;
	}

	public void setId(ReactionReviewId id) {
		this.id = id;
	}

	public Review getReview() {
		return review;
	}

	public void setReview(Review review) {
		this.review = review;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public React getReact() {
		return react;
	}

	public void setReact(React react) {
		this.react = react;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ReactionReview other = (ReactionReview) obj;
		return Objects.equals(id, other.id);
	}

}
