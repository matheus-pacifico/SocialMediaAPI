package pacifico.mvm.trailblaze.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.model.UserFollows;
import pacifico.mvm.trailblaze.model.ids.UserFollowsId;

@Repository
public interface UserFollowsRepository extends JpaRepository<UserFollows, UserFollowsId> {

    @Query("""
        SELECT uf
        FROM UserFollows uf
        JOIN FETCH uf.follower
        WHERE uf.followed.id = :userId
    """)
    List<UserFollows> findFollowers(@Param("userId") Long userId);

    @Query("""
        SELECT uf
        FROM UserFollows uf
        JOIN FETCH uf.followed
        WHERE uf.follower.id = :userId
    """)
    List<UserFollows> findFolloweds(@Param("userId") Long userId);

    @Modifying
    @Query("""
        DELETE FROM UserFollows uf
        WHERE uf.id.followerId = :followerId
          AND uf.id.followedId = :followedId
    """)
    int deleteFollow(@Param("followerId") Long followerId, @Param("followedId") Long followedId);

}