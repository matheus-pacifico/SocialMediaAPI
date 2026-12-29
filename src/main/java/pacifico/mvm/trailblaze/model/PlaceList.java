package pacifico.mvm.trailblaze.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
@JsonInclude(content = Include.NON_NULL)
public class PlaceList extends AbstractEntityList {
	
	@JsonIgnoreProperties({"user"})
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
			name="SAVED_PLACE_LIST_PLACE",
			joinColumns = @JoinColumn(name="place_list_id", columnDefinition = "BIGINT"),
			inverseJoinColumns = {   
					@JoinColumn(name = "saved_by_id", referencedColumnName = "saved_by_id"),
					@JoinColumn(name = "place_id", referencedColumnName = "place_id")
			}
	)
	private Set<SavedPlace> savedPlaces = new HashSet<>();

	public PlaceList() {
		super();
	}

	public PlaceList(Long id, String name, Privacy privacy, User creator) {
		super(id, name, privacy, creator);
	}

	public Set<SavedPlace> getSavedPlaces() {
		return savedPlaces;
	}

	public void setSavedPlaces(Set<SavedPlace> savedPlaces) {
		this.savedPlaces = savedPlaces;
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
		PlaceList other = (PlaceList) obj;
		return Objects.equals(id, other.id);
	}

}
