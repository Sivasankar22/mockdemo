package security;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;
import java.util.List;

@Component
public class JwtTokenUtil {
    // In production inject via env var
    private final String secret = "a3f5c7d9e1b2c4f6a8d0e2f4b6c8d0e1a3f5c7d9e1b2c4f6a8d0e2f4b6c8d0e1";
    private final Key key = Keys.hmacShaKeyFor(secret.getBytes());

    public String generateToken(String subject, List<String> roles, long ttlMillis) {
        return Jwts.builder()
                .setSubject(subject)
                .claim("roles", roles)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + ttlMillis))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public Jws<Claims> parse(String token) {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
    }
}

