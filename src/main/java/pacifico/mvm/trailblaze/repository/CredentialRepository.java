package pacifico.mvm.trailblaze.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.model.Credential;

@Repository
public interface CredentialRepository extends JpaRepository<Credential, Long> {

	@Query("""
		SELECT c
		FROM Credential c
		WHERE c.email = :email
	""")
	Optional<Credential> findForAuthenticationByEmail(@Param("email") String email);
	
	@Query("""
		SELECT c
		FROM Credential c
		JOIN FETCH c.user u
		WHERE u.username = :username
	""")
	Optional<Credential> findForAuthenticationByUsername(@Param("username") String username);

	boolean existsByEmail(String email);

	@Modifying
	@Query("""
		UPDATE Credential c
		SET c.passwordHash = :passwordHash
		WHERE c.email = :email
	""")
	int updatePasswordHash(@Param("email") String email, @Param("passwordHash") String passwordHash);

	@Modifying
	@Query("""
		UPDATE Credential c
		SET c.email = :newEmail
		WHERE c.email = :currentEmail
	""")
	int updateEmail(@Param("currentEmail") String currentEmail, @Param("newEmail") String newEmail);

}
