package pacifico.mvm.trailblaze.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.dto.response.UserProfileDTO;
import pacifico.mvm.trailblaze.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);

	boolean existsByUsername(String username);

	@Query("""
        SELECT new pacifico.mvm.trailblaze.dto.response.UserProfileDTO(
            u.id,
            u.photoPath,
            u.name,
            u.username,
            u.bio,
            u.isPublic,
            u.postCount,
            (SELECT COUNT(uf) FROM UserFollows uf WHERE uf.followed.id = u.id),
            (SELECT COUNT(uf) FROM UserFollows uf WHERE uf.follower.id = u.id)
        )
        FROM User u
        WHERE u.username = :username
    """)
	Optional<UserProfileDTO> findProfileByUsername(@Param("username") String username);

}
