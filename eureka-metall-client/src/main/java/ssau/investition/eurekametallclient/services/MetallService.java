package ssau.investition.eurekametallclient.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssau.investition.eurekametallclient.models.Metall;
import ssau.investition.eurekametallclient.models.UserMetall;
import ssau.investition.eurekametallclient.repositories.MetallRepository;
import ssau.investition.eurekametallclient.repositories.UserMetallRepository;

import java.util.List;

@Service
public class MetallService {
    private final MetallRepository metallRepository;
    private final UserMetallRepository userMetallRepository;

    @Autowired
    public MetallService(MetallRepository metallRepository, UserMetallRepository userMetallRepository) {
        this.metallRepository = metallRepository;
        this.userMetallRepository = userMetallRepository;
    }

    public List<Metall> getAllMetalls() {
        return metallRepository.findAll();
    }

    public List<UserMetall> getAllUserMetallsByUserPacketId(long userPacketId) {
        return userMetallRepository.findAllByUserPacketId(userPacketId);
    }

    @Transactional
    public double deleteByPacketId(int idPacket) {
        double sum = 0;
        for (UserMetall userMetall: userMetallRepository.findAllByUserPacketId(idPacket)) {
            sum += userMetall.getValue() * userMetall.getMetall().getValue();
        }
        userMetallRepository.deleteByUserPacketId(idPacket);
        return sum;
    }

    public void createDefault(long userPacketId) {
        List<Metall> metallList = getAllMetalls();
        for (Metall metall: metallList) {
            UserMetall userMetall = new UserMetall();
            userMetall.setMetall(metall);
            userMetall.setUserPacketId(userPacketId);
            userMetall.setValue(0L);
            userMetallRepository.save(userMetall);
        }
    }

    public void save(UserMetall metall) {
        userMetallRepository.save(metall);
    }
}
