package ssau.investition.authserver.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ssau.investition.authserver.models.UserPacket;

@Repository
public interface UserPacketRepository  extends JpaRepository<UserPacket, Integer> {
}
