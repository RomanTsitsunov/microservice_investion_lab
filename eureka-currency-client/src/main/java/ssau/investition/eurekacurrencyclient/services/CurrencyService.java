package ssau.investition.eurekacurrencyclient.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssau.investition.eurekacurrencyclient.models.Currency;
import ssau.investition.eurekacurrencyclient.models.UserCurrency;
import ssau.investition.eurekacurrencyclient.repositories.CurrencyRepository;
import ssau.investition.eurekacurrencyclient.repositories.UserCurrencyRepository;

import java.util.List;

@Service
public class CurrencyService {
    private final CurrencyRepository currencyRepository;
    private final UserCurrencyRepository userCurrencyRepository;

    @Autowired
    public CurrencyService(CurrencyRepository currencyRepository, UserCurrencyRepository userCurrencyRepository) {
        this.currencyRepository = currencyRepository;
        this.userCurrencyRepository = userCurrencyRepository;
    }

    public List<Currency> getAllCurrencies() {
        return currencyRepository.findAll();
    }

    public List<UserCurrency> getAllUserCurrenciesByUserPacketId(long userPacketId) {
        return userCurrencyRepository.findAllByUserPacketId(userPacketId);
    }

    @Transactional
    public double deleteByPacketId(int idPacket) {
        double sum = 0;
        for (UserCurrency userCurrency: userCurrencyRepository.findAllByUserPacketId(idPacket)) {
            sum += userCurrency.getValue() * userCurrency.getCurrency().getValue();
        }
        userCurrencyRepository.deleteByUserPacketId(idPacket);
        return sum;
    }

    public void createDefault(long userPacketId) {
        List<Currency> currencies = getAllCurrencies();
        for (Currency currency: currencies) {
            UserCurrency userCurrency = new UserCurrency();
            userCurrency.setCurrency(currency);
            userCurrency.setUserPacketId(userPacketId);
            userCurrency.setValue(0L);
            userCurrencyRepository.save(userCurrency);
        }
    }

    public void save(UserCurrency currency) {
        userCurrencyRepository.save(currency);
    }
}
