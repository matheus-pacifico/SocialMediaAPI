package pacifico.mvm.trailblaze.model.reports;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import pacifico.mvm.trailblaze.model.Comment;
import pacifico.mvm.trailblaze.model.User;

@Entity
public final class CommentReport extends AbstractReport {
	
	@ManyToOne
	@JoinColumn(name = "comment_id", columnDefinition = "BIGINT", nullable = false, updatable = false)
	private Comment comment;

	public CommentReport() {
		super();
	}
	
	public CommentReport(Long id, String description, long reportedAt, ReportReason reportReason, User user, Comment comment) {
		super(id, description, reportedAt, reportReason, user);
		this.comment = comment;
	}

	public Comment getComment() {
		return comment;
	}

	public void setComment(Comment comment) {
		this.comment = comment;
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
		CommentReport other = (CommentReport) obj;
		return Objects.equals(id, other.id);
	}
	
}
