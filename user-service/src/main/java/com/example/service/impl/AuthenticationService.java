package com.example.service.impl;

import com.example.dto.request.AuthRequest;
import com.example.dto.request.IntrospectRequest;
import com.example.dto.response.AuthResponse;
import com.example.dto.response.IntrospectResponse;
import com.example.exception.AppException;
import com.example.exception.ErrorCode;
import com.example.model.User;
import com.example.repository.UserRepository;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.StringJoiner;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = lombok.AccessLevel.PRIVATE)
public class AuthenticationService {
    UserRepository userRepository;
    PasswordEncoder passwordEncoder;

    @NonFinal
    @Value("${jwt.secret-key}")
    private String SECRET_KEY;

    @NonFinal
    @Value("${jwt.valid-duration}")
    private Long VALID_DURATION;


    public AuthResponse authenticate(AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        boolean authenticated = passwordEncoder.matches(request.getPassword(), user.getPassword());
        if (!authenticated) {
            throw new AppException(ErrorCode.INVALID_PASSWORD);
        }
        String token = generateToken(user);
        return  AuthResponse.builder()
                .token(token)
                .build();
    }

    public String generateToken(User user) {
        JWSHeader jwsHeader = new JWSHeader(JWSAlgorithm.HS256);
        JWTClaimsSet jwtClaimsSet = new JWTClaimsSet.Builder()
                .subject(user.getId())
                .issuer("thanhtx.com")
                .issueTime(new Date())
                .claim("scope", buildScope(user))
                .expirationTime(new Date(Instant.now().plus(VALID_DURATION, ChronoUnit.SECONDS).toEpochMilli()))
                .build();
        Payload payload = new Payload(jwtClaimsSet.toJSONObject());
        JWSObject jwsObject = new JWSObject(jwsHeader, payload);

        try {
            jwsObject.sign(new MACSigner(SECRET_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            throw new RuntimeException(e);
        }
    }

    private String buildScope(User user) {
        StringJoiner stringJoiner = new StringJoiner(" ");
        if (user.getRole() != null ) {
            stringJoiner.add("ROLE_"+user.getRole());
        } else {
            stringJoiner.add("default");
        }
        return stringJoiner.toString();
    }

    public IntrospectResponse introspect(IntrospectRequest request)  {
        var token = request.getToken();
        boolean isValid = true;
        try {
            verifyToken(token);
        } catch (AppException | JOSEException | ParseException e) {
            isValid = false;
        }
        return IntrospectResponse.builder().valid(isValid).build();
    }
    private SignedJWT verifyToken(String token) throws ParseException, JOSEException {
        JWSVerifier verifier = new MACVerifier(SECRET_KEY.getBytes());
        SignedJWT signedJWT = SignedJWT.parse(token);
        if (!signedJWT.getJWTClaimsSet().getIssuer().equals("thanhtx.com")) {
            throw new JOSEException("Invalid token issuer");
        }
        if (signedJWT.getJWTClaimsSet().getExpirationTime().before(new Date())) {
            throw new JOSEException("Token has expired");
        }
        // Verify the signature
        if (!signedJWT.verify(verifier)) {
            throw new JOSEException("Invalid token signature");
        }
        return signedJWT;
    }
}
