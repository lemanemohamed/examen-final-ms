package enset.ma.msgetionbenificiere.query.dao;

import enset.ma.msgetionbenificiere.query.entities.Benificier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BenificiereRepo extends JpaRepository<Benificier,String> {
}
