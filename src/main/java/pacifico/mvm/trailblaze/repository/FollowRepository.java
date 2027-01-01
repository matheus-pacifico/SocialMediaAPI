package pacifico.mvm.trailblaze.repository;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class FollowRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public CreateFollowResult follow(Long requesterId, Long receiverId) {

        Number result = (Number) entityManager
            .createNativeQuery("SELECT create_follow(:requesterId, :receiverId)")
            .setParameter("requesterId", requesterId)
            .setParameter("receiverId", receiverId)
            .getSingleResult();

        return CreateFollowResult.fromCode(result.intValue());
    }

    public ApproveRequestResult approveRequest(Long requesterId, Long receiverId) {

        Number result = (Number) entityManager
            .createNativeQuery("SELECT approve_follow_request(:requesterId, :receiverId)")
            .setParameter("requesterId", requesterId)
            .setParameter("receiverId", receiverId)
            .getSingleResult();

        return ApproveRequestResult.fromCode(result.intValue());
    }

    public DeleteRequestResult deleteRequest(Long requesterId, Long receiverId) {

        Number result = (Number) entityManager
            .createNativeQuery("SELECT delete_follow_request(:requesterId, :receiverId)")
            .setParameter("requesterId", requesterId)
            .setParameter("receiverId", receiverId)
            .getSingleResult();

        return DeleteRequestResult.fromCode(result.intValue());
    }

    public enum CreateFollowResult {
        FOLLOWING(0),
        REQUESTED(1),
        ALREADY_FOLLOWING(2),
        REQUEST_ALREADY_EXISTS(3),
        USER_NOT_FOUND(4);

        private final int code;

        CreateFollowResult(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static CreateFollowResult fromCode(int code) {
            for (CreateFollowResult result : values()) {
                if (result.code == code) return result;
            }
            throw new IllegalArgumentException("Invalid CreateFollowResult code: " + code);
        }
    }

    public enum ApproveRequestResult {
        ACCEPTED(0),
        REQUEST_NOT_FOUND(1),
        ALREADY_FOLLOWING(2),
        USER_NOT_FOUND(3);

        private final int code;

        ApproveRequestResult(int code) {
            this.code = code;
        }

        public int getCode() {
            return code;
        }

        public static ApproveRequestResult fromCode(int code) {
            for (ApproveRequestResult result : values()) {
                if (result.code == code) return result;
            }
            throw new IllegalArgumentException("Invalid ApproveRequestResult code: " + code);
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
