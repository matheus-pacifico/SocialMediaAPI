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
public class TourItem implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;

	@JsonIgnoreProperties(value = {"items"}, allowSetters = true)
	@ManyToOne(optional = false)
	@JoinColumn(name = "tour_id", columnDefinition = "BIGINT", updatable = false)
	private Tour tour;

	@JsonIgnoreProperties(value = {"exclusiveTour"}, allowSetters = true)
	@ManyToOne
	@JoinColumn(name = "post_id", columnDefinition = "BIGINT")
	private Post post;

	@ManyToOne
	@JoinColumn(name = "place_id", columnDefinition = "BIGINT")
	private Place place;

	@Column(nullable = false)
	private int position;

	public TourItem() {

	}

	public TourItem(Tour tour, Post post, Place place, int position) {
		this.tour = tour;
		this.post = post;
		this.place = place;
		this.position = position;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Tour getTour() {
		return tour;
	}

	public void setTour(Tour tour) {
		this.tour = tour;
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
		TourItem other = (TourItem) obj;
		return Objects.equals(id, other.id);
	}

}
