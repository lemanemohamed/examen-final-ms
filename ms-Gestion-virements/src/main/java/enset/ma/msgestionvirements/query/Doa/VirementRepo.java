package enset.ma.msgestionvirements.query.Doa;

import enset.ma.msgestionvirements.query.entities.Virement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VirementRepo extends JpaRepository<Virement,String> {
}
