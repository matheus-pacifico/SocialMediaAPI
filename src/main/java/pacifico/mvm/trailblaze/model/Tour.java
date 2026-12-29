package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

@Entity
@Table(schema = "places")
public class Tour implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;

	@Column(length = 80, nullable = false)
	private String name;

	@Column(length = 800)
	private String description;

	private LocalDate startDate;

	private LocalDate endDate;
	
	@JsonIgnoreProperties(value = {"tours"}, allowSetters = true)
	@ManyToOne(optional = false)
	@JoinColumn(name = "creator_id", nullable = false, updatable = false)
	private User creator;

	@JsonIgnoreProperties(value = {"items"}, allowSetters = true)
	@ManyToOne
	@JoinColumn(name = "exclusive_trip_id")
	private Trip exclusiveTrip;

	@JsonIgnoreProperties(value = {"tour"}, allowSetters = true)
	@OneToMany(mappedBy = "tour", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("position ASC")
	private List<TourItem> items = new ArrayList<>();

	public Tour() {

	}

	public Tour(String name, String description, LocalDate startDate, LocalDate endDate, User creator) {
		this.name = name;
		this.description = description;
		this.startDate = startDate;
		this.endDate = endDate;
		this.creator = creator;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public User getCreator() {
		return creator;
	}

	public void setCreator(User creator) {
		this.creator = creator;
	}

	public Trip getExclusiveTrip() {
		return exclusiveTrip;
	}

	public void setExclusiveTrip(Trip exclusiveTrip) {
		this.exclusiveTrip = exclusiveTrip;
	}

	public List<TourItem> getItems() {
		return items;
	}

	public void setItems(List<TourItem> items) {
		this.items = items;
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
		Tour other = (Tour) obj;
		return Objects.equals(id, other.id);
	}
}
