package ssau.investition.eurekametallclient.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ssau.investition.eurekametallclient.models.UserMetall;

import java.util.List;

@Repository
public interface UserMetallRepository extends JpaRepository<UserMetall, Integer> {
    List<UserMetall> findAllByUserPacketId(long userPacketId);
    Long deleteByUserPacketId(long userPacketId);
}
