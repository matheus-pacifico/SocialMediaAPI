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
public class PostList extends AbstractEntityList {
	
	@JsonIgnoreProperties({"user"})
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
			name="SAVED_POST_LIST_POST",
			joinColumns = @JoinColumn(name="post_list_id", columnDefinition = "BIGINT"),
			inverseJoinColumns = {   
					@JoinColumn(name = "saved_by_id", referencedColumnName = "saved_by_id"),
					@JoinColumn(name = "post_id", referencedColumnName = "post_id")
			}
	)
	private Set<SavedPost> savedPosts = new HashSet<>();

	public PostList() {
		super();
	}

	public PostList(Long id, String name, Privacy privacy, User creator) {
		super(id, name, privacy, creator);
	}

	public Set<SavedPost> getSavedPosts() {
		return savedPosts;
	}

	public void setSavedPosts(Set<SavedPost> savedPosts) {
		this.savedPosts = savedPosts;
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
		PostList other = (PostList) obj;
		return Objects.equals(id, other.id);
	}

}
