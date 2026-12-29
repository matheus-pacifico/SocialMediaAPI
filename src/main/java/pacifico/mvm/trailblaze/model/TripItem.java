package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TripItem implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;

	@JsonIgnoreProperties(value = {"items"}, allowSetters = true)
	@ManyToOne(optional = false)
	@JoinColumn(name = "trip_id", columnDefinition = "BIGINT", updatable = false)
	private Trip trip;

	@JsonIgnoreProperties(value = {"items", "exclusiveTrip"}, allowSetters = true)
	@ManyToOne
	@JoinColumn(name = "post_id", columnDefinition = "BIGINT")
	private Post post;

	@ManyToOne
	@JoinColumn(name = "place_id", columnDefinition = "BIGINT")
	private Place place;

	@JsonIgnoreProperties(value = {"items", "exclusiveTrip"}, allowSetters = true)
	@ManyToOne
	@JoinColumn(name = "tour_id", columnDefinition = "BIGINT")
	private Tour tour;

	@Column(nullable = false)
	private int position;

	public TripItem() {

	}

	public TripItem(Trip trip, Post post, Place place, int position) {
		this.trip = trip;
		this.post = post;
		this.place = place;
		this.position = position;
	}

	public TripItem(Trip trip, Post post, Place place, Tour tour, int position) {
		this.trip = trip;
		this.post = post;
		this.place = place;
		this.tour = tour;
		this.position = position;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Trip getTrip() {
		return trip;
	}

	public void setTrip(Trip trip) {
		this.trip = trip;
	}

	public Post getPost() {
		return post;
	}

	public void setPost(Post post) {
		this.post = post;
	}

	public Place getPlace() {
		return place;
	}

	public void setPlace(Place place) {
		this.place = place;
	}

	public Tour getTour() {
		return tour;
	}

	public void setTour(Tour tour) {
		this.tour = tour;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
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
		TripItem other = (TripItem) obj;
		return Objects.equals(id, other.id);
	}

}
