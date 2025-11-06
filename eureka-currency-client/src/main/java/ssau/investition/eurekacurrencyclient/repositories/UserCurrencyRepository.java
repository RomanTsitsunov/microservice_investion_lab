package ssau.investition.eurekacurrencyclient.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ssau.investition.eurekacurrencyclient.models.UserCurrency;

import java.util.List;

@Repository
public interface UserCurrencyRepository extends JpaRepository<UserCurrency, Integer> {
    List<UserCurrency> findAllByUserPacketId(long userPacketId);
    Long deleteByUserPacketId(long userPacketId);
}
