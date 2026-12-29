package pacifico.mvm.trailblaze.repository.reports;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pacifico.mvm.trailblaze.model.reports.UserReport;

@Repository
public interface UserReportRepository extends JpaRepository<UserReport, Long> {

}
