package pacifico.mvm.trailblaze.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class AbstractEntityList implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	protected Long id;
	
	@Column(length = 42, nullable = false)
	protected String name;
	
	@Column(columnDefinition = "varchar(8) default 'PRIVATE'", nullable = false)
	@Enumerated(EnumType.STRING)
	protected Privacy privacy = Privacy.PRIVATE;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "creator_id", columnDefinition = "BIGINT")
	protected User creator;

	public AbstractEntityList() {
		
	}

	public AbstractEntityList(Long id, String name, Privacy privacy, User creator) {
		this.id = id;
		this.name = name;
		this.privacy = privacy;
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

	public Privacy getPrivacy() {
		return privacy;
	}

	public void setPrivacy(Privacy privacy) {
		this.privacy = privacy;
	}

	public User getCreator() {
		return creator;
	}

	public void setCreator(User creator) {
		this.creator = creator;
	}
	
	@Override
	public abstract int hashCode();

	@Override
	public abstract boolean equals(Object obj);
	
}
