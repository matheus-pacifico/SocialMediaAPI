package pacifico.mvm.trailblaze.repository;

import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.model.Post;
import pacifico.mvm.trailblaze.projection.PostManagementProjection;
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
        AND p.exclusive_tour_id IS NULL AND p.exclusive_trip_id IS NULL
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

    @Query(value = """
        SELECT
            p.id AS "id",
            p.post_code AS "postCode",
            p.caption,
            p.like_count AS "likeCount",
            p.comment_count AS "commentCount",
            p.created_at AS "createdAt",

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
        WHERE p.user_id = :profileId
        AND p.is_not_archived = TRUE
        AND p.exclusive_tour_id IS NULL AND p.exclusive_trip_id IS NULL
        AND (
            u.is_public = TRUE
            OR u.id = :viewerId
            OR EXISTS (
                SELECT 1
                FROM user_follows uf
                WHERE uf.follower_id = :viewerId
                    AND uf.followed_id = u.id
            )
        )
        GROUP BY p.id, pl.id
        ORDER BY p.created_at DESC, p.id DESC
    """, nativeQuery = true)
    Slice<PostProjection> findProfilePosts(
        @Param("profileId") Long profileId,
        @Param("viewerId") Long viewerId,
        Pageable pageable
    );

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
        JOIN user_follows uf
            ON uf.followed_id = u.id
        AND uf.follower_id = :viewerId
        LEFT JOIN place pl ON pl.id = p.place_id
        LEFT JOIN media m ON m.post_id = p.id
        WHERE p.is_not_archived = TRUE
        AND p.exclusive_tour_id IS NULL AND p.exclusive_trip_id IS NULL
        GROUP BY p.id, u.id, pl.id
        ORDER BY p.created_at DESC, p.id DESC
    """, nativeQuery = true)
    Slice<PostProjection> findFeedPosts(
        @Param("viewerId") Long viewerId,
        Pageable pageable
    );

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

            COALESCE(
                ARRAY_AGG(m.path ORDER BY m.id)
                FILTER (WHERE m.path IS NOT NULL),
                '{}'
            ) AS medias
        FROM post p
        JOIN "user" u ON u.id = p.user_id
        JOIN place pl ON pl.id = p.place_id
        LEFT JOIN media m ON m.post_id = p.id
        WHERE pl.id = :placeId
        AND p.is_not_archived = TRUE AND u.is_public = TRUE
        AND p.exclusive_tour_id IS NULL AND p.exclusive_trip_id IS NULL
        GROUP BY p.id, u.id, pl.id
        ORDER BY p.created_at DESC, p.id DESC
    """, nativeQuery = true)
    Slice<PostProjection> findPostsByPlaceOrderByCreatedAt(
        @Param("placeId") Long placeId,
        Pageable pageable
    );

    @Query(value = """
        WITH ranked_posts AS (
            SELECT
                p.id,
                p.post_code,
                p.caption,
                p.like_count,
                p.comment_count,
                p.created_at,
                p.user_id,
                (
                    (LN(1 + GREATEST(p.like_count, 0)) * 1.0 + LN(1 + GREATEST(p.comment_count, 0)) * 2.0)
                    / POWER(
                        1.0 + GREATEST(
                            (get_now() - p.created_at) / 3600000.0,  -- hours
                            0.0
                        ) / 120.0,
                        1.2
                    )
                ) AS relevance_score
            FROM post p
            JOIN "user" u ON u.id = p.user_id
            WHERE p.place_id = :placeId
            AND p.is_not_archived = TRUE AND u.is_public = TRUE
            AND p.exclusive_tour_id IS NULL AND p.exclusive_trip_id IS NULL
        )
        SELECT
            rp.post_code AS "postCode",
            rp.caption,
            rp.like_count AS "likeCount",
            rp.comment_count AS "commentCount",
            rp.created_at AS "createdAt",
            rp.id AS "postId",
            u.id AS "userId",
            u.username,
            u.name AS "userFullName",
            u.photo_Path AS "userPhotoPath",
            COALESCE(
                ARRAY_AGG(m.path ORDER BY m.id) FILTER (WHERE m.path IS NOT NULL),
                '{}'
            ) AS medias
        FROM ranked_posts rp
        JOIN "user" u ON u.id = rp.user_id
        LEFT JOIN media m ON m.post_id = rp.id
        GROUP BY
            rp.id,
            rp.post_code,
            rp.caption,
            rp.like_count,
            rp.comment_count,
            rp.created_at,
            rp.relevance_score,
            u.id
        ORDER BY
            rp.relevance_score DESC,
            rp.created_at DESC,
            rp.id DESC
    """, nativeQuery = true)
    Slice<PostProjection> findPostsByPlaceOrderByRelevance(
        @Param("placeId") Long placeId,
        Pageable pageable
    );

    @Query(value = """
        WITH ranked_posts AS (
            SELECT
                p.id,
                p.post_code,
                p.caption,
                p.like_count,
                p.comment_count,
                p.created_at,
                p.user_id,
                P.place_id,
                (
                    (LN(1 + GREATEST(p.like_count, 0)) * 1.0 + LN(1 + GREATEST(p.comment_count, 0)) * 2.3)
                    / POWER(
                        1.0 + GREATEST(
                            (get_now() - p.created_at) / 3600000.0,  -- hours
                            0.0
                        ) / 48.0,
                        1.38
                )) AS relevance_score
            FROM post p
            JOIN "user" u ON u.id = p.user_id
            JOIN post_hashtag ph ON ph.post_id = p.id
            JOIN hashtag h ON h.id = ph.hashtag_id
            WHERE h.name = :hashtag
            AND p.is_not_archived = TRUE AND u.is_public = TRUE
            AND p.exclusive_tour_id IS NULL AND p.exclusive_trip_id IS NULL
        )
        SELECT
            rp.post_code AS "postCode",
            rp.caption,
            rp.like_count AS "likeCount",
            rp.comment_count AS "commentCount",
            rp.created_at AS "createdAt",
            rp.id AS "postId",
            u.id AS "userId",
            u.username,
            u.name AS "userFullName",
            u.photo_Path AS "userPhotoPath",
            pl.id AS "placeId",
            pl.name AS "placeName",
            COALESCE(
                ARRAY_AGG(m.path ORDER BY m.id) FILTER (WHERE m.path IS NOT NULL),
                '{}'
            ) AS medias
        FROM ranked_posts rp
        JOIN "user" u ON u.id = rp.user_id
        LEFT JOIN media m ON m.post_id = rp.id
        LEFT JOIN place pl ON pl.id = rp.place_id
        GROUP BY
            rp.id,
            rp.post_code,
            rp.caption,
            rp.like_count,
            rp.comment_count,
            rp.created_at,
            rp.relevance_score,
            u.id,
            pl.id
        ORDER BY
            rp.relevance_score DESC,
            rp.created_at DESC,
            rp.id DESC
    """, nativeQuery = true)
    Slice<PostProjection> findPostsByHashtagOrderByRelevance(
        @Param("hashtag") String hashtag,
        Pageable pageable
    );

    @Query(value = """
        SELECT
            p.id AS "id",
            p.post_code AS "postCode",
            p.caption,
            p.like_count AS "likeCount",
            p.comment_count AS "commentCount",
            p.created_at AS "createdAt",

            pl.id AS "placeId",
            pl.name AS "placeName",

            tr.id AS "exclusiveTripId",
            tr.name AS "exclusiveTripName",

            to.id AS "exclusiveTourId",
            to.name AS "exclusiveTourName",

            COALESCE(
                ARRAY_AGG(m.path ORDER BY m.id)
                    FILTER (WHERE m.path IS NOT NULL),
                '{}'
            ) AS medias
        FROM post p
        LEFT JOIN place pl ON pl.id = p.place_id
        LEFT JOIN trip tr ON tr.id = p.exclusive_trip_id
        LEFT JOIN tour to ON to.id = p.exclusive_tour_id
        LEFT JOIN media m ON m.post_id = p.id
        WHERE p.user_id = :userId
        AND p.is_not_archived = FALSE
        GROUP BY p.id, pl.id, tr.id, to.id
        ORDER BY p.created_at DESC, p.id DESC
    """, nativeQuery = true)
    Slice<PostManagementProjection> findArchivedPosts(
        @Param("userId") Long userId,
        Pageable pageable
    );

    @Query(value = """
        SELECT
            p.id AS "id",
            p.post_code AS "postCode",
            p.caption,
            p.like_count AS "likeCount",
            p.comment_count AS "commentCount",
            p.created_at AS "createdAt",

            pl.id AS "placeId",
            pl.name AS "placeName",

            tr.id AS "exclusiveTripId",
            tr.name AS "exclusiveTripName",

            to.id AS "exclusiveTourId",
            to.name AS "exclusiveTourName",

            COALESCE(
                ARRAY_AGG(m.path ORDER BY m.id)
                    FILTER (WHERE m.path IS NOT NULL),
                '{}'
            ) AS medias
        FROM post p
        LEFT JOIN place pl ON pl.id = p.place_id
        LEFT JOIN trip tr ON tr.id = p.exclusive_trip_id
        LEFT JOIN tour to ON to.id = p.exclusive_tour_id
        LEFT JOIN media m ON m.post_id = p.id
        WHERE p.user_id = :userId
        AND p.is_not_archived = TRUE
        AND (:startTimestamp IS NULL OR p.created_at >= :startTimestamp)
        AND (:endTimestamp IS NULL OR p.created_at < :endTimestamp)
        GROUP BY p.id, pl.id, tr.id, to.id
        """, nativeQuery = true)
    Slice<PostManagementProjection> findActivePosts(
        @Param("userId") Long userId,
        @Param("startTimestamp") Long startTimestamp,
        @Param("endTimestamp") Long endTimestamp,
        Pageable pageable
    );

}
