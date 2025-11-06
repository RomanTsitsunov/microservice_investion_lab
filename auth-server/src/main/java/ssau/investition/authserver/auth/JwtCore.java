package ssau.investition.authserver.auth;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtCore {
    @Value("${auth-server.property.secret}")
    private String secret;
    @Value("${auth-server.property.lifetime.sec}")
    private long lifetime;

    public String generateToken(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + lifetime * 1000))
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    public String getNameFromJwt(String token) {
        byte[] bytes = Decoders.BASE64.decode(secret);
        SecretKey key = Keys.hmacShaKeyFor(bytes);
        return Jwts.parser().verifyWith(key).build().parseClaimsJws(token).getBody().getSubject();
    }
}
