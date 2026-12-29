package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

@Entity
@Table(
		indexes = {
				@Index(name = "idx_lat_lon", columnList = "latitude, longitude"),
				@Index(name = "idx_name", columnList = "name")
		},
		uniqueConstraints = @UniqueConstraint(name = "unique_lat_lon_name", columnNames = {"latitude", "longitude", "name"})
)
public class Place implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;
	
	@Min(-90) @Max(90)
	@Column(precision = 8, scale = 6, nullable = false)
	private BigDecimal latitude;

	@Min(-180) @Max(180)
	@Column(precision = 9, scale = 6, nullable = false)
	private BigDecimal longitude;
	
	@Column(length = 90)
	private String name;

	@Column(length = 40)
	private String provider;

	@Column(length = 160)
	private String providerPlaceId;
	
	@Min(0)	
	@Column(columnDefinition = "INT DEFAULT 0")
	private int postCount;
	
	@Min(0)
	@Column(columnDefinition = "INT DEFAULT 0")
	private int reviewCount;
	
	@JsonIgnoreProperties({"place"})
	@OneToMany(mappedBy = "place")
	private List<Review> reviews;

	@JsonIgnoreProperties({"place"})
	@OneToMany(mappedBy = "place")
	private List<Post> posts;

	@JsonIgnoreProperties({"place"})
	@OneToMany(mappedBy = "place")
	private List<UserPlaceStatus> userPlaceStatuses;

	@JsonIgnoreProperties(value = {"place"}, allowSetters = true)
	@OneToMany(mappedBy = "place", cascade = CascadeType.REMOVE)
	private List<FavoritePlace> favorites;
	
	public Place() {
	
	}
	
	public Place(Long id, BigDecimal latitude, BigDecimal longitude) {
		this.id = id;
		this.latitude = latitude;
		this.longitude = longitude;
	}
	
	public Place(Long id, BigDecimal latitude, BigDecimal longitude, String name) {
		this.id = id;
		this.latitude = latitude;
		this.longitude = longitude;
		this.name = name;
	}

	public Place(Long id, BigDecimal latitude, BigDecimal longitude, String name, String provider, String providerPlaceId) {
		this(id, latitude, longitude, name);
		this.provider = provider;
		this.providerPlaceId = providerPlaceId;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BigDecimal getLatitude() {
		return latitude;
	}

	public void setLatitude(BigDecimal latitude) {
		this.latitude = latitude;
	}

	public BigDecimal getLongitude() {
		return longitude;
	}

	public void setLongitude(BigDecimal longitude) {
		this.longitude = longitude;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getProvider() {
		return provider;
	}

	public void setProvider(String provider) {
		this.provider = provider;
	}

	public String getProviderPlaceId() {
		return providerPlaceId;
	}

	public void setProviderPlaceId(String providerPlaceId) {
		this.providerPlaceId = providerPlaceId;
	}

	public List<Review> getReviews() {
		return reviews;
	}

	public void setReviews(List<Review> reviews) {
		this.reviews = reviews;
	}

	public List<Post> getPosts() {
		return posts;
	}

	public void setPosts(List<Post> posts) {
		this.posts = posts;
	}

	public List<UserPlaceStatus> getPlaceStatuses() {
		return userPlaceStatuses;
	}

	public void setPlaceStatuses(List<UserPlaceStatus> userPlaceStatuses) {
		this.userPlaceStatuses = userPlaceStatuses;
	}

	public List<FavoritePlace> getFavorites() {
		return favorites;
	}

	public void setFavorites(List<FavoritePlace> favorites) {
		this.favorites = favorites;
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
		Place other = (Place) obj;
		return Objects.equals(id, other.id);
	}

}
