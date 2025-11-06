package ssau.investition.authserver.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ssau.investition.authserver.auth.JwtCore;
import ssau.investition.authserver.messaging.RabbitProducer;
import ssau.investition.authserver.models.User;
import ssau.investition.authserver.models.UserPacket;
import ssau.investition.authserver.services.UserPacketService;
import ssau.investition.authserver.services.UserService;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;

@RestController
public class AuthController {
    private AuthenticationManager authenticationManager;
    private JwtCore jwtCore;
    private UserService userService;
    private UserPacketService userPacketService;

    @Autowired
    public void setUserPacketService(UserPacketService userPacketService) {
        this.userPacketService = userPacketService;
    }

    @Autowired
    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    @Autowired
    public void setJwtCore(JwtCore jwtCore) {
        this.jwtCore = jwtCore;
    }

    @Autowired
    public void setAuthenticationManager(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String login, @RequestParam String pass) throws IOException, TimeoutException {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login, pass));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtCore.generateToken(authentication);
        RabbitProducer.produce(jwtCore.getNameFromJwt(token) + " logged in");
        return ResponseEntity.ok(token);
    }

    @GetMapping("/user")
    public User user(@RequestHeader String authorization) {
        return userService.loadUserByToken(authorization);
    }

    @GetMapping("/user-packet-by-user/{id}")
    public List<UserPacket> userPacketList(@PathVariable int id) {
        return userService.loadPacketsByUserId(id);
    }

    @GetMapping("/test")
    public Map<String, Object> test() {
        return Map.of("key1", "value", "key2", 5);
    }

    @PostMapping("/add/{idUser}")
    public UserPacket add(@PathVariable("idUser") int idUser, @RequestBody UserPacket userPacket) {
        try {
            userPacketService.save(idUser, userPacket);
            return userPacket;
        }
        catch (Exception e) {
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") int id) {
        userPacketService.deleteById(id);
    }

    @GetMapping("/user-packet/{idPacket}")
    public UserPacket userPacket(@PathVariable int idPacket) {
        return userPacketService.loadPacketByid(idPacket);
    }

    @PostMapping("/balans/{login}")
    public User balans(@PathVariable String login, @RequestParam double balans) throws IOException, TimeoutException {
        return userService.changeBalans(login, balans);
    }
}
