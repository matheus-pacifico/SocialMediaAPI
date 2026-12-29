package pacifico.mvm.trailblaze.repository;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class FollowRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public FollowResult follow(Long requesterId, Long receiverId) {

        Number result = (Number) entityManager
            .createNativeQuery("SELECT public.follow(:requesterId, :receiverId)")
            .setParameter("requesterId", requesterId)
            .setParameter("receiverId", receiverId)
            .getSingleResult();

        return FollowResult.fromCode(result.intValue());
    }

    public AcceptRequestResult acceptRequest(Long requesterId, Long receiverId) {

        Number result = (Number) entityManager
            .createNativeQuery("SELECT accept_follow_request(:requesterId, :receiverId)")
            .setParameter("requesterId", requesterId)
            .setParameter("receiverId", receiverId)
            .getSingleResult();

        return AcceptRequestResult.fromCode(result.intValue());
    }

    public DeleteRequestResult deleteRequest(Long requesterId, Long receiverId) {

        Number result = (Number) entityManager
            .createNativeQuery("SELECT delete_follow_request(:requesterId, :receiverId)")
            .setParameter("requesterId", requesterId)
            .setParameter("receiverId", receiverId)
            .getSingleResult();

        return DeleteRequestResult.fromCode(result.intValue());
    }

    public enum FollowResult {
        FOLLOWING(0),
        REQUESTED(1),
        ALREADY_FOLLOWING(2),
        REQUEST_ALREADY_EXISTS(3),
        USER_NOT_FOUND(4);

        private final int code;

        FollowResult(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static FollowResult fromCode(int code) {
            for (FollowResult result : values()) {
                if (result.code == code) return result;
            }
            throw new IllegalArgumentException("Invalid FollowResult code: " + code);
        }
    }

    public enum AcceptRequestResult {
        ACCEPTED(0),
        REQUEST_NOT_FOUND(1),
        ALREADY_FOLLOWING(2),
        USER_NOT_FOUND(3);

        private final int code;

        AcceptRequestResult(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static AcceptRequestResult fromCode(int code) {
            for (AcceptRequestResult result : values()) {
                if (result.code == code) return result;
            }
            throw new IllegalArgumentException("Invalid AcceptRequestResult code: " + code);
        }
    }

    public enum DeleteRequestResult {
        DELETED(0),
        REQUEST_NOT_FOUND(1);

        private final int code;

        DeleteRequestResult(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static DeleteRequestResult fromCode(int code) {
            for (DeleteRequestResult result : values()) {
                if (result.code == code) return result;
            }
            throw new IllegalArgumentException("Invalid DeleteRequestResult code: " + code);
        }
    }

}
