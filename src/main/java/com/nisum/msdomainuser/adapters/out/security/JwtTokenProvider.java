
package com.nisum.msdomainuser.adapters.out.security;

import com.nisum.msdomainuser.domain.model.User;
import com.nisum.msdomainuser.domain.port.out.IssueTokenPort;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Component
public class JwtTokenProvider implements IssueTokenPort {

  @Value("${security.jwt.secret}")
  private String secret;

  @Value("${security.jwt.ttlSeconds:3600}")
  private long ttl;

  @Override
  public String issueFor(User user) {
    var key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    var now = Instant.now();
    return Jwts.builder()
            .subject(user.getEmail())
            .issuedAt(Date.from(now))
            .expiration(Date.from(now.plusSeconds(ttl)))
            .claim("uid", user.getId().toString())
            .signWith(key)
            .compact();
  }
}
