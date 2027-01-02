package pacifico.mvm.trailblaze.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.dto.response.UserDTO;
import pacifico.mvm.trailblaze.model.UserFollows;
import pacifico.mvm.trailblaze.model.ids.UserFollowsId;

@Repository
public interface UserFollowsRepository extends JpaRepository<UserFollows, UserFollowsId> {

    @Query("""
        SELECT new pacifico.mvm.trailblaze.dto.response.UserDTO(
            u.id,
            u.username,
            u.name,
            u.photoPath,
            EXISTS (
                SELECT 1
                FROM UserFollows uf2
                WHERE uf2.follower.id = :viewerId
                AND uf2.followed.id = u.id
            )
        )
        FROM UserFollows uf
        JOIN uf.follower u
        WHERE uf.followed.id = :profileId
        AND (
            uf.followed.isPublic = true
            OR uf.followed.id = :viewerId
            OR EXISTS (
                SELECT 1
                FROM UserFollows access
                WHERE access.follower.id = :viewerId
                    AND access.followed.id = :profileId
            )
        )
    """)
    Slice<UserDTO> findFollowers(
        @Param("profileId") Long profileId,
        @Param("viewerId") Long viewerId,
        Pageable pageable
    );

    @Query("""
        SELECT new pacifico.mvm.trailblaze.dto.response.UserDTO(
            u.id,
            u.username,
            u.name,
            u.photoPath,
            CASE
                WHEN uf.follower.id = :viewerId THEN TRUE
                ELSE EXISTS (
                    SELECT 1
                    FROM UserFollows uf2
                    WHERE uf2.follower.id = :viewerId
                    AND uf2.followed.id = u.id
                )
            END
        )
        FROM UserFollows uf
        JOIN uf.followed u
        WHERE uf.follower.id = :profileId
        AND (
            uf.follower.isPublic = true
            OR uf.follower.id = :viewerId
            OR EXISTS (
                SELECT 1
                FROM UserFollows access
                WHERE access.follower.id = :viewerId
                    AND access.followed.id = :profileId
            )
        )
    """)
    Slice<UserDTO> findFolloweds(
        @Param("profileId") Long profileId,
        @Param("viewerId") Long viewerId,
        Pageable pageable
    );

    @Modifying(clearAutomatically = true)
    @Query("""
        DELETE FROM UserFollows uf
        WHERE uf.id.followerId = :followerId
          AND uf.id.followedId = :followedId
    """)
    int deleteFollow(@Param("followerId") Long followerId, @Param("followedId") Long followedId);

}