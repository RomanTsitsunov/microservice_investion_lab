package ssau.investition.authserver.services;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import ssau.investition.authserver.auth.JwtCore;
import ssau.investition.authserver.auth.UserDetailsImpl;
import ssau.investition.authserver.models.User;
import ssau.investition.authserver.models.UserPacket;
import ssau.investition.authserver.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService implements UserDetailsService {
    private UserRepository userRepository;
    private JwtCore jwtCore;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Autowired
    public void setJwtCore(JwtCore jwtCore) {
        this.jwtCore = jwtCore;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByLogin(username).orElseThrow(()  -> new UsernameNotFoundException(username));

        return UserDetailsImpl.build(user);
    }

    public List<UserPacket> loadPacketsByUserId(int userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            return new ArrayList<>();
        } else {
            return user.getUserPacketList();
        }
    }

    public User loadUserByToken(String authorization) {
        return userRepository.findByLogin(jwtCore.getNameFromJwt(authorization.substring(7))).orElse(null);
    }

    @Transactional
    public User changeBalans(String login, double balans) {
        User user = userRepository.findByLogin(login).orElse(null);
        user.setBalans(balans);
        return userRepository.save(user);
    }
}
