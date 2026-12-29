package pacifico.mvm.trailblaze.model;

import java.io.Serializable;
import java.util.Objects;

import org.hibernate.annotations.Generated;
import org.hibernate.generator.EventType;

import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;

@Entity
public class Credential implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@Generated(event = EventType.INSERT)
	@Column(columnDefinition = "BIGINT DEFAULT next_id()", insertable = false, updatable = false)
	private Long id;
	
	@Email
	@Column(nullable = false, unique = true)
	private String email;

	@JsonProperty(access = Access.WRITE_ONLY)
	@Column(nullable = false, length = 255)
	private String passwordHash;
	
	@Column(columnDefinition = "BOOLEAN DEFAULT FALSE", insertable = false, nullable = false)
	private boolean isEmailVerified;
	
	@JsonIncludeProperties({"username", "name"})
	@OneToOne
	@JoinColumn(name = "user_id", columnDefinition = "BIGINT", nullable = false, unique = true)
	private User user;
	
	public Credential() {
		
	}
	
	public Credential(Long id, String email, String passwordHash, User user) {
		this.id = id;
		this.email = email;
		this.passwordHash = passwordHash;
		this.user = user;
	}
	
	public Credential(Long id, String email, String passwordHash, boolean isEmailVerified, User user) {
		this.id = id;
		this.email = email;
		this.passwordHash = passwordHash;
		this.isEmailVerified = isEmailVerified;
		this.user = user;
	}


	
	public User getUser() {
		return user;
	}
	
	public void setUser(User user) {
		this.user = user;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPasswordHash() {
    return passwordHash;
}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public boolean isEmailVerified() {
		return isEmailVerified;
	}

	public void setEmailVerified(boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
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
		Credential other = (Credential) obj;
		return Objects.equals(id, other.id);
	}

}
