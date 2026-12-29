package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.Min;
import pacifico.mvm.trailblaze.model.reports.CommentReport;

@Entity
public class Comment implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;
	
	@Column(length = 450, updatable = false, nullable = false)
	private String content;
	
	@Min(0)	
	@Column(columnDefinition = "INT DEFAULT 0", insertable = false)
	private int likes;
	
	@Min(0)
	@Column(columnDefinition = "INT DEFAULT 0", insertable = false)
	private int dislikes;
	
	@Column(columnDefinition = "BIGINT DEFAULT get_now()", insertable = false, nullable = false, updatable = false)
	private long createdAt;

	@ManyToOne(optional = false)
	@JoinColumn(name = "user_id", columnDefinition = "BIGINT")
	private User user;
    
	@JsonIgnoreProperties(value = {"comments"}, allowSetters = true)
	@ManyToOne(optional = true)
	@JoinColumn(name = "post_id", columnDefinition = "BIGINT")
	private Post post;
	
	@JsonIgnoreProperties(value = {"comment", "user"}, allowSetters = true)
	@OneToMany(mappedBy = "comment")
	private List<ReactionComment> reactionComments = new ArrayList<>();
	
	@JsonIgnore
	@OneToMany(mappedBy = "comment", cascade = CascadeType.REMOVE)
	private List<CommentReport> reports;    
    
	@ManyToOne
	@JoinColumn(name = "root_comment_id", columnDefinition = "BIGINT")
	private Comment rootComment;
    
	@ManyToOne
	@JoinColumn(name = "parent_comment_id", columnDefinition = "BIGINT")
	private Comment parentComment;
	
	public Comment() {
		
	}

	public Comment(Long id, String content, User user, long createdAt, Post post) {
		this.id = id;
		this.content = content;
		this.user = user;
		this.createdAt = createdAt;
		this.post = post;
		this.rootComment = null;
		this.parentComment = null;
	}
	
	public Comment(Long id, String content, User user, long createdAt, Comment rootComment, Comment parentComment) {
		this.id = id;
		this.content = content;
		this.user = user;
		this.createdAt = createdAt;
		this.post = null;
		this.rootComment = rootComment;
		this.parentComment = parentComment;
	}
	
	public Comment(Long id, String content, int likes, int dislikes, long createdAt, User user,
			Post post) {
		this.id = id;
		this.content = content;
		this.likes = likes;
		this.dislikes = dislikes;
		this.createdAt = createdAt;
		this.user = user;
		this.post = post;
		this.rootComment = null;
		this.parentComment = null;
	}

	public Comment(Long id, String content, int likes, int dislikes, long createdAt, User user, Comment rootComment, Comment parentComment) {
		this.id = id;
		this.content = content;
		this.likes = likes;
		this.dislikes = dislikes;
		this.createdAt = createdAt;
		this.user = user;
		this.rootComment = rootComment;
		this.parentComment = parentComment;
		this.post = null;
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public int getLikes() {
		return likes;
	}

	public void setLikes(int likes) {
		this.likes = likes;
	}

	public int getDislikes() {
		return dislikes;
	}

	public void setDislikes(int dislikes) {
		this.dislikes = dislikes;
	}

	public long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(long createdAt) {
		this.createdAt = createdAt;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
	}

	public Comment getRootComment() {
		return rootComment;
	}

	public void setRootComment(Comment rootComment) {
		this.rootComment = rootComment;
	}

	public Comment getParentComment() {
		return parentComment;
	}

	public void setParentComment(Comment parentComment) {
		this.parentComment = parentComment;
	}

	public List<ReactionComment> getReactionComments() {
		return reactionComments;
	}

	public void setReactionComments(List<ReactionComment> reactionComments) {
		this.reactionComments = reactionComments;
	}

	public List<CommentReport> getReports() {
		return reports;
	}

	public void setReports(List<CommentReport> reports) {
		this.reports = reports;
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
		Comment other = (Comment) obj;
		return Objects.equals(id, other.id);
	}

}
