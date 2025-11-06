package ssau.investition.authserver.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ssau.investition.authserver.models.UserPacket;
import ssau.investition.authserver.repositories.UserPacketRepository;
import ssau.investition.authserver.repositories.UserRepository;

@Service
public class UserPacketService {
    private UserRepository userRepository;
    private UserPacketRepository userPacketRepository;

    @Autowired
    public void setUserRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Autowired
    public void setUserPacketRepository(UserPacketRepository userPacketRepository) {
        this.userPacketRepository = userPacketRepository;
    }

    public void save(int idUser, UserPacket userPacket) {
        userPacket.setUser(userRepository.findById(idUser).orElse(null));
        userPacketRepository.save(userPacket);
    }

    public void deleteById(int id) {
        userPacketRepository.deleteById(id);
    }

    public UserPacket loadPacketByid(int idPacket) {
        return userPacketRepository.findById(idPacket).orElse(null);
    }
}
