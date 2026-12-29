package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;

@Entity
@Table(
	indexes = {
			@Index(name = "idx_post_code", columnList = "postCode", unique = true),
			@Index(name = "idx_caption_search", columnList = "caption")
	}
)
public class Post implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;
	
	@Column(nullable = false)
	private String postCode;
	
	@JsonIgnoreProperties(value = {"posts", "postCount"}, allowSetters = true)	
	@ManyToOne(optional = false)
	@JoinColumn(name = "user_id", columnDefinition = "BIGINT", nullable = false, updatable = false)
	private User user;
	
	@Column(length = 700)
	private String caption;
	
	@Min(0)	
	@Column(columnDefinition = "INT DEFAULT 0", insertable = false)
	private int likeCount;
	
	@Min(0)
	@Column(columnDefinition = "INT DEFAULT 0", insertable = false)
	private int commentCount;
	
	@Column(columnDefinition = "BIGINT DEFAULT get_now()", insertable = false, nullable = false, updatable = false)
	private long createdAt;
	
	@Column(columnDefinition = "BOOLEAN DEFAULT TRUE", insertable = false, nullable = false)
	private boolean isNotArchived;

	@ManyToOne
	@JoinColumn(name = "place_id", columnDefinition = "BIGINT")
	private Place place;

	@JsonIgnoreProperties(value = {"items"}, allowSetters = true)
	@ManyToOne
	@JoinColumn(name = "exclusive_trip_id", columnDefinition = "BIGINT")
	private Trip exclusiveTrip;

	@JsonIgnoreProperties(value = {"items"}, allowSetters = true)
	@ManyToOne
	@JoinColumn(name = "exclusive_tour_id", columnDefinition = "BIGINT")
	private Tour exclusiveTour;

	@JsonIgnoreProperties(value = {"post"}, allowSetters = true)
	@OneToMany(mappedBy = "post", fetch = FetchType.EAGER)
	private Set<Media> medias = new HashSet<>();
	
	@JsonIgnoreProperties(value = {"post"}, allowSetters = true)
	@OneToMany(mappedBy = "post")
	private List<Comment> comments;
	
	@JsonIgnore
	@OneToMany(mappedBy = "post", cascade = CascadeType.REMOVE)
	private List<PostLike> postLikes = new ArrayList<>();
	
	@JsonIgnore
	@ManyToMany(cascade = CascadeType.PERSIST, mappedBy = "posts")
	private Set<Hashtag> hashtags;

	public Post() {
	
	}

	public Post(Long id, String postCode, User user, String caption, int likeCount, int commentCount, long createdAt, boolean isNotArchived,
			Place place) {
		this.id = id;
		this.postCode = postCode;
		this.user = user;
		this.caption = caption;
		this.likeCount = likeCount;
		this.commentCount = commentCount;
		this.createdAt = createdAt;
		this.isNotArchived = isNotArchived;
		this.place = place;
		this.medias = null;
	}

	public Post(Long id, String postCode, User user, String caption, int likeCount, int commentCount, long createdAt, boolean isNotArchived,
			Place place, Set<Media> medias) {
		this.id = id;
		this.postCode = postCode;
		this.user = user;
		this.caption = caption;
		this.likeCount = likeCount;
		this.commentCount = commentCount;
		this.createdAt = createdAt;
		this.isNotArchived = isNotArchived;
		this.place = place;
		this.medias = medias;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getPostCode() {
		return postCode;
	}

	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}

	public int getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(int likeCount) {
		this.likeCount = likeCount;
	}

	public int getCommentCount() {
		return commentCount;
	}

	public void setCommentCount(int commentCount) {
		this.commentCount = commentCount;
	}

	public long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(long createdAt) {
		this.createdAt = createdAt;
	}
	
	public Place getPlace() {
		return place;
	}

	public void setPlace(Place place) {
		this.place = place;
	}

	public Trip getExclusiveTrip() {
		return exclusiveTrip;
	}

	public void setExclusiveTrip(Trip exclusiveTrip) {
		this.exclusiveTrip = exclusiveTrip;
	}

	public Tour getExclusiveTour() {
		return exclusiveTour;
	}

	public void setExclusiveTour(Tour exclusiveTour) {
		this.exclusiveTour = exclusiveTour;
	}

	public List<Comment> getComments() {
		return comments;
	}

	public void setComments(List<Comment> comments) {
		this.comments = comments;
	}

	public List<PostLike> getPostLikes() {
		return postLikes;
	}

	public void setPostLikes(List<PostLike> postLikes) {
		this.postLikes = postLikes;
	}

	public boolean isNotArchived() {
		return isNotArchived;
	}

	public void setNotArchived(boolean isNotArchived) {
		this.isNotArchived = isNotArchived;
	}

	public Set<Media> getMedias() {
		return medias;
	}

	public void setMedias(Set<Media> medias) {
		this.medias = medias;
	}

	public Set<Hashtag> getHashtags() {
		return hashtags;
	}

	public void setHashtags(Set<Hashtag> hashtags) {
		this.hashtags = hashtags;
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
		Post other = (Post) obj;
		return Objects.equals(id, other.id);
	}
    
}
