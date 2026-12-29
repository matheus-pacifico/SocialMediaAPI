package pacifico.mvm.trailblaze.model.reports;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import pacifico.mvm.trailblaze.model.Post;
import pacifico.mvm.trailblaze.model.User;

@Entity
public final class PostReport extends AbstractReport {
	
	@ManyToOne
	@JoinColumn(name = "post_id", columnDefinition = "BIGINT", updatable = false, nullable = false)
	private Post post;

	public PostReport() {
		super();
	}

	public PostReport(Long id, String description, long reportedAt, ReportReason reportReason, User user, Post post) {
		super(id, description, reportedAt, reportReason, user);
		this.post = post;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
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
		PostReport other = (PostReport) obj;
		return Objects.equals(id, other.id);
	}

}
