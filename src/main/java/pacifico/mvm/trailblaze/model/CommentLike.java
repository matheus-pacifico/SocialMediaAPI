package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import pacifico.mvm.trailblaze.model.ids.CommentLikeId;

@Entity
public class CommentLike implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private CommentLikeId id;

	@JsonIgnoreProperties({"comments", "commentLikes"})
	@ManyToOne
	@MapsId("userId")
	@JoinColumn(name = "user_id")
	private User user;

	@JsonIgnoreProperties({"commentLikes", "post", "user"})
	@ManyToOne
	@MapsId("commentId")
	@JoinColumn(name = "comment_id")
	private Comment comment;

	@Column(columnDefinition = "BIGINT DEFAULT get_now()", insertable = false, updatable = false)
	private long likedAt;

	public CommentLike() {

	}

	public CommentLike(User user, Comment comment, long likedAt) {
		this.id = new CommentLikeId(user.getId(), comment.getId());
		this.user = user;
		this.comment = comment;
		this.likedAt = likedAt;
	}

	public CommentLike(CommentLikeId id, User user, Comment comment, long likedAt) {
		this.id = id;
		this.user = user;
		this.comment = comment;
		this.likedAt = likedAt;
	}

	public CommentLikeId getId() {
		return id;
	}

	public void setId(CommentLikeId id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Comment getComment() {
		return comment;
	}

	public void setComment(Comment comment) {
		this.comment = comment;
	}

	public long getLikedAt() {
		return likedAt;
	}

	public void setLikedAt(long likedAt) {
		this.likedAt = likedAt;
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
		CommentLike other = (CommentLike) obj;
		return Objects.equals(id, other.id);
	}
	
}
