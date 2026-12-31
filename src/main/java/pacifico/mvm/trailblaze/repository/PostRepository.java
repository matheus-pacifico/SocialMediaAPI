package pacifico.mvm.trailblaze.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.model.Post;
import pacifico.mvm.trailblaze.projection.PostProjection;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    @Query(value = """
        SELECT
            p.id AS "id",
            p.post_code AS "postCode",
            p.caption,
            p.like_count AS "likeCount",
            p.comment_count AS "commentCount",
            p.created_at AS "createdAt",

            u.id AS "userId",
            u.photo_path AS "userPhotoPath",
            u.username AS "username",
            u.name AS "userFullName",

            pl.id AS "placeId",
            pl.name AS "placeName",

            COALESCE(
                ARRAY_AGG(m.path ORDER BY m.id)
                FILTER (WHERE m.path IS NOT NULL),
                '{}'
            ) AS medias
        FROM post p
        JOIN "user" u ON u.id = p.user_id
        LEFT JOIN place pl ON pl.id = p.place_id
        LEFT JOIN media m ON m.post_id = p.id
        WHERE p.post_code = :postCode
        AND p.is_not_archived = TRUE
        AND (
            u.is_public = TRUE
            OR EXISTS (
                SELECT 1
                FROM user_follows uf
                WHERE uf.follower_id = :viewerId
                    AND uf.followed_id = u.id
            )
        )
        GROUP BY p.id, u.id, pl.id
    """, nativeQuery = true)
    Optional<PostProjection> findByPostCode(@Param("postCode") String postCode, @Param("viewerId") Long viewerId);

}
