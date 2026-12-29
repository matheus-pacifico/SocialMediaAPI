package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(name = "user_place_review", columnNames = {"user_id", "place_id"}))
public class Review implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;
	
	@Min(1)
	@Max(10)
	@Column(nullable = false)
	private byte rating;
    
	@Column(length = 400)
	private String comment;
    
	@Column(columnDefinition = "BOOLEAN DEFAULT FALSE", nullable = false)
	private boolean wasPhysicallyPresent;
    
	@Min(0)	
	@Column(columnDefinition = "INT DEFAULT 0", insertable = false)
	private int likes;	
	
	@Min(0)	
	@Column(columnDefinition = "INT DEFAULT 0", insertable = false)
	private int dislikes;
	
	@ManyToOne
	@JoinColumn(name = "user_id", columnDefinition = "BIGINT")
	private User author;
    
	@Column(columnDefinition = "BIGINT DEFAULT get_now()", insertable = false, nullable = false)
	private long createdAt;
    
	@JsonIgnoreProperties(value = {"reviews", "posts"}, allowSetters = true)
	@ManyToOne(optional = false)
	@JoinColumn(name = "place_id", columnDefinition = "BIGINT")
	private Place place;
    
	public Review() {
		
	}

	public Review(Long id, byte rating, String comment, boolean wasPhysicallyPresent,
			User author, Place place) {
		this.id = id;
		this.rating = rating;
		this.comment = comment;
		this.wasPhysicallyPresent = wasPhysicallyPresent;
		this.author = author;
		this.place = place;
	}

	public Review(Long id, byte rating, String comment, boolean wasPhysicallyPresent,
			User author, Place place, long createdAt) {
		this.id = id;
		this.rating = rating;
		this.comment = comment;
		this.wasPhysicallyPresent = wasPhysicallyPresent;
		this.author = author;
		this.place = place;
		this.createdAt = createdAt;
	}
	
	public Review(Long id, byte rating, String comment, boolean wasPhysicallyPresent, int likes,
			int dislikes, User author, Place place) {
		this.id = id;
		this.rating = rating;
		this.comment = comment;
		this.wasPhysicallyPresent = wasPhysicallyPresent;
		this.likes = likes;
		this.dislikes = dislikes;
		this.author = author;
		this.place = place;
	}

	public Review(Long id, byte rating, String comment, boolean wasPhysicallyPresent, int likes,
			int dislikes, User author, Place place, long createdAt) {
		this.id = id;
		this.rating = rating;
		this.comment = comment;
		this.wasPhysicallyPresent = wasPhysicallyPresent;
		this.likes = likes;
		this.dislikes = dislikes;
		this.author = author;
		this.place = place;
		this.createdAt = createdAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public byte getRating() {
		return rating;
	}

	public void setRating(byte rating) {
		this.rating = rating;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public boolean isWasPhysicallyPresent() {
		return wasPhysicallyPresent;
	}

	public void setWasPhysicallyPresent(boolean wasPhysicallyPresent) {
		this.wasPhysicallyPresent = wasPhysicallyPresent;
	}

	public User getAuthor() {
		return author;
	}

	public void setAuthor(User author) {
		this.author = author;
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
		Review other = (Review) obj;
		return Objects.equals(id, other.id);
	}
    
}
