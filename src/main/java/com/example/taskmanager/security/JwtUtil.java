// // // package com.example.taskmanager.security;

// // // import io.jsonwebtoken.Claims;
// // // import io.jsonwebtoken.Jwts;
// // // import io.jsonwebtoken.SignatureAlgorithm;
// // // import io.jsonwebtoken.security.Keys;
// // // import org.springframework.beans.factory.annotation.Value;
// // // import org.springframework.security.core.userdetails.UserDetails;
// // // import org.springframework.stereotype.Component;

// // // import java.security.Key;
// // // import java.util.Date;
// // // import java.util.HashMap;
// // // import java.util.Map;
// // // import java.util.function.Function;

// // // @Component
// // // public class JwtUtil {
// // //     @Value("${jwt.secret}")
// // //     private String secret;

// // //     @Value("${jwt.expiration}")
// // //     private Long expiration;

// // //     private Key getSigningKey() {
// // //         return Keys.hmacShaKeyFor(secret.getBytes());
// // //     }

// // //     public String generateToken(UserDetails userDetails) {
// // //         Map<String, Object> claims = new HashMap<>();
// // //         return createToken(claims, userDetails.getUsername());
// // //     }

// // //     private String createToken(Map<String, Object> claims, String subject) {
// // //         return Jwts.builder()
// // //                 .setClaims(claims)
// // //                 .setSubject(subject)
// // //                 .setIssuedAt(new Date(System.currentTimeMillis()))
// // //                 .setExpiration(new Date(System.currentTimeMillis() + expiration))
// // //                 .signWith(getSigningKey(), SignatureAlgorithm.HS256)
// // //                 .compact();
// // //     }

// // //     public String extractUsername(String token) {
// // //         return extractClaim(token, Claims::getSubject);
// // //     }

// // //     public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
// // //         final Claims claims = extractAllClaims(token);
// // //         return claimsResolver.apply(claims);
// // //     }

// // //     private Claims extractAllClaims(String token) {
// // //     return Jwts.parser()
// // //         .setSigningKey(getSigningKey())
// // //         .parseClaimsJws(token)
// // //         .getBody();
// // // }

// // //     public Boolean isTokenExpired(String token) {
// // //         return extractExpiration(token).before(new Date());
// // //     }

// // //     public Date extractExpiration(String token) {
// // //         return extractClaim(token, Claims::getExpiration);
// // //     }

// // //     public Boolean validateToken(String token, UserDetails userDetails) {
// // //         final String username = extractUsername(token);
// // //         return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
// // //     }
// // // }













// // package com.example.taskmanager.security;

// // import io.jsonwebtoken.Claims;
// // import io.jsonwebtoken.Jwts;
// // import io.jsonwebtoken.SignatureAlgorithm;
// // import io.jsonwebtoken.security.Keys;
// // import org.springframework.beans.factory.annotation.Value;
// // import org.springframework.security.core.userdetails.UserDetails;
// // import org.springframework.stereotype.Component;
// // import com.example.taskmanager.entity.User; // Added import for User entity

// // import java.security.Key;
// // import java.util.Date;
// // import java.util.HashMap;
// // import java.util.Map;
// // import java.util.function.Function;

// // @Component
// // public class JwtUtil {
// //     @Value("${jwt.secret}")
// //     private String secret;

// //     @Value("${jwt.expiration}")
// //     private Long expiration;

// //     private Key getSigningKey() {
// //         return Keys.hmacShaKeyFor(secret.getBytes());
// //     }

// //     public String generateToken(UserDetails userDetails) {
// //         Map<String, Object> claims = new HashMap<>();
// //         claims.put("userId", ((User) userDetails).getId()); // Cast to User to get id
// //         return createToken(claims, userDetails.getUsername());
// //     }

// //     private String createToken(Map<String, Object> claims, String subject) {
// //         return Jwts.builder()
// //                 .setClaims(claims)
// //                 .setSubject(subject)
// //                 .setIssuedAt(new Date(System.currentTimeMillis()))
// //                 .setExpiration(new Date(System.currentTimeMillis() + expiration))
// //                 .signWith(getSigningKey(), SignatureAlgorithm.HS256)
// //                 .compact();
// //     }

// //     public String extractUsername(String token) {
// //         return extractClaim(token, Claims::getSubject);
// //     }

// //     public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
// //         final Claims claims = extractAllClaims(token);
// //         return claimsResolver.apply(claims);
// //     }

// //     private Claims extractAllClaims(String token) {
// //         return Jwts.parser()
// //                 .setSigningKey(getSigningKey())
// //                 .parseClaimsJws(token)
// //                 .getBody();
// //     }

// //     public Boolean isTokenExpired(String token) {
// //         return extractExpiration(token).before(new Date());
// //     }

// //     public Date extractExpiration(String token) {
// //         return extractClaim(token, Claims::getExpiration);
// //     }

// //     public Boolean validateToken(String token, UserDetails userDetails) {
// //         final String username = extractUsername(token);
// //         return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
// //     }

// //     // New method to extract userId (optional, for debugging or future use)
// //     public Long extractUserId(String token) {
// //         return extractClaim(token, claims -> (Long) claims.get("userId"));
// //     }
// // }





// package com.example.taskmanager.security;

// import io.jsonwebtoken.Claims;
// import io.jsonwebtoken.Jwts;
// import io.jsonwebtoken.SignatureAlgorithm;
// import io.jsonwebtoken.security.Keys;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.stereotype.Component;

// import java.security.Key;
// import java.util.Date;
// import java.util.HashMap;
// import java.util.Map;
// import java.util.function.Function;

// @Component
// public class JwtUtil {
//     @Value("${jwt.secret}")
//     private String secret;

//     @Value("${jwt.expiration}")
//     private Long expiration;

//     private Key getSigningKey() {
//         // FIX: Use proper key generation
//         byte[] keyBytes = secret.getBytes();
//         return Keys.hmacShaKeyFor(keyBytes);
//     }

//     public String generateToken(UserDetails userDetails) {
//         Map<String, Object> claims = new HashMap<>();
//         // FIX: Remove the User cast - just use username
//         return createToken(claims, userDetails.getUsername());
//     }

//     private String createToken(Map<String, Object> claims, String subject) {
//         return Jwts.builder()
//                 .setClaims(claims)
//                 .setSubject(subject)
//                 .setIssuedAt(new Date(System.currentTimeMillis()))
//                 .setExpiration(new Date(System.currentTimeMillis() + expiration))
//                 .signWith(getSigningKey(), SignatureAlgorithm.HS256)
//                 .compact();
//     }

//     public String extractUsername(String token) {
//         return extractClaim(token, Claims::getSubject);
//     }

//     public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//         final Claims claims = extractAllClaims(token);
//         return claimsResolver.apply(claims);
//     }

//     private Claims extractAllClaims(String token) {
//         return Jwts.parserBuilder()
//                 .setSigningKey(getSigningKey())
//                 .build()
//                 .parseClaimsJws(token)
//                 .getBody();
//     }

//     public Boolean isTokenExpired(String token) {
//         return extractExpiration(token).before(new Date());
//     }

//     public Date extractExpiration(String token) {
//         return extractClaim(token, Claims::getExpiration);
//     }

//     public Boolean validateToken(String token, UserDetails userDetails) {
//         final String username = extractUsername(token);
//         return (username != null && username.equals(userDetails.getUsername()) && !isTokenExpired(token));
//     }
// }



// package com.example.taskmanager.security;

// import io.jsonwebtoken.Claims;
// import io.jsonwebtoken.Jwts;
// import io.jsonwebtoken.SignatureAlgorithm;
// import io.jsonwebtoken.security.Keys;
// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.security.core.userdetails.UserDetails;
// import org.springframework.stereotype.Component;

// import java.security.Key;
// import java.util.Date;
// import java.util.HashMap;
// import java.util.Map;
// import java.util.function.Function;

// @Component
// public class JwtUtil {
//     @Value("${jwt.secret}")
//     private String secret;

//     @Value("${jwt.expiration}")
//     private Long expiration;

//     private Key getSigningKey() {
//         byte[] keyBytes = secret.getBytes();
//         return Keys.hmacShaKeyFor(keyBytes);
//     }

//     public String generateToken(UserDetails userDetails) {
//         Map<String, Object> claims = new HashMap<>();
//         // FIX: No cast needed - just use the UserDetails methods
//         return createToken(claims, userDetails.getUsername());
//     }

//     private String createToken(Map<String, Object> claims, String subject) {
//         return Jwts.builder()
//                 .setClaims(claims)
//                 .setSubject(subject)
//                 .setIssuedAt(new Date(System.currentTimeMillis()))
//                 .setExpiration(new Date(System.currentTimeMillis() + expiration))
//                 .signWith(getSigningKey(), SignatureAlgorithm.HS256)
//                 .compact();
//     }

//     public String extractUsername(String token) {
//         return extractClaim(token, Claims::getSubject);
//     }

//     public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
//         final Claims claims = extractAllClaims(token);
//         return claimsResolver.apply(claims);
//     }

//     private Claims extractAllClaims(String token) {
//         return Jwts.parserBuilder()
//                 .setSigningKey(getSigningKey())
//                 .build()
//                 .parseClaimsJws(token)
//                 .getBody();
//     }

//     public Boolean isTokenExpired(String token) {
//         return extractExpiration(token).before(new Date());
//     }

//     public Date extractExpiration(String token) {
//         return extractClaim(token, Claims::getExpiration);
//     }

//     public Boolean validateToken(String token, UserDetails userDetails) {
//         final String username = extractUsername(token);
//         return (username != null && username.equals(userDetails.getUsername()) && !isTokenExpired(token));
//     }
// }





package com.example.taskmanager.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.spec.SecretKeySpec;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // SIMPLE FIX: Use direct secret string
    private Key getSigningKey() {
        return new SecretKeySpec(secret.getBytes(), SignatureAlgorithm.HS256.getJcaName());
    }

    public String generateToken(UserDetails userDetails) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, userDetails.getUsername());
    }

    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expiration))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUsername(token);
        return (username != null && username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }
}