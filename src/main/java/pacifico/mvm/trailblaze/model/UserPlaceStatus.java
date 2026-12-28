package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import pacifico.mvm.trailblaze.model.ids.UserPlaceStatusId;

@Entity
public class UserPlaceStatus implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private UserPlaceStatusId id;

	@JsonIgnoreProperties(value = {"userPlaceStatuses"})
	@ManyToOne
	@MapsId("userId")
	@JoinColumn(name = "user_id")
	private User user;

	@JsonIgnoreProperties({"userPlaceStatuses"})
	@ManyToOne
	@MapsId("placeId")
	@JoinColumn(name = "place_id")
	private Place place;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 15)
	private VisitStatus visitStatus;

	@Column(columnDefinition = "BIGINT DEFAULT get_now()", insertable = false, nullable = false, updatable = false)
	private long createdAt;

	public UserPlaceStatus() {

	}

	public UserPlaceStatus(UserPlaceStatusId id, User user, Place place, VisitStatus visitStatus) {
		this.id = id;
		this.user = user;
		this.place = place;
		this.visitStatus = visitStatus;
	}

	public UserPlaceStatus(UserPlaceStatusId id, User user, Place place, VisitStatus visitStatus, long createdAt) {
		this.id = id;
		this.user = user;
		this.place = place;
		this.visitStatus = visitStatus;
		this.createdAt = createdAt;
	}

	public UserPlaceStatusId getId() {
		return id;
	}

	public void setId(UserPlaceStatusId id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Place getPlace() {
		return place;
	}

	public void setPlace(Place place) {
		this.place = place;
	}

	public VisitStatus getVisitStatus() {
		return visitStatus;
	}

	public void setVisitStatus(VisitStatus visitStatus) {
		this.visitStatus = visitStatus;
	}

	public long getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(long createdAt) {
		this.createdAt = createdAt;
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
		UserPlaceStatus other = (UserPlaceStatus) obj;
		return Objects.equals(id, other.id);
	}

}

