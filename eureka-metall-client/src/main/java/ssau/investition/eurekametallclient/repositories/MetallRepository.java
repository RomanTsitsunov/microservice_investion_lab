package ssau.investition.eurekametallclient.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ssau.investition.eurekametallclient.models.Metall;

@Repository
public interface MetallRepository extends JpaRepository<Metall, Integer> {
}
