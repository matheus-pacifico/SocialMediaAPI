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
import pacifico.mvm.trailblaze.model.ids.FavoritePlaceId;

@Entity
public class FavoritePlace implements Serializable {

	private static final long serialVersionUID = 1L;

	@EmbeddedId
	private FavoritePlaceId id;

	@JsonIgnoreProperties(value = {"id", "favoritePlaces"})
	@ManyToOne(optional = false)
	@MapsId("userId")
	@JoinColumn(name = "user_id", nullable = false, updatable = false)
	private User user;

	@JsonIgnoreProperties(value = {"id", "favorites"})
	@ManyToOne(optional = false)
	@MapsId("placeId")
	@JoinColumn(name = "place_id", nullable = false, updatable = false)
	private Place place;
    
	@Column(columnDefinition = "BIGINT DEFAULT get_now()", insertable = false, nullable = false, updatable = false)
	private long favoritedAt;

	public FavoritePlace() {

	}

	public FavoritePlace(FavoritePlaceId id, User user, Place place, long favoritedAt) {
		this.id = id;
		this.user = user;
		this.place = place;
		this.favoritedAt = favoritedAt;
	}

	public FavoritePlaceId getId() {
		return id;
	}

	public void setId(FavoritePlaceId id) {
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

	public long getFavoritedAt() {
		return favoritedAt;
	}

	public void setFavoritedAt(long favoritedAt) {
		this.favoritedAt = favoritedAt;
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
		FavoritePlace other = (FavoritePlace) obj;
		return Objects.equals(id, other.id);
	}
	
}
