package com.security.auth_api.Services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoder;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

//import static sun.net.www.protocol.http.AuthenticatorKeys.getKey;

@Service

public class JWTService {

//    you can generate the key like this to


    private String secretKey = "" ;

    public JWTService() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance("HmacSHA256");
SecretKey sk =keyGen.generateKey();
secretKey = Base64.getEncoder().encodeToString(sk.getEncoded());
    }

    public String generateToken(String userName){

        // NOte the  token must have  a subject which is either a username , expiring data and issue date

//        Map is a key value pair
        Map<String ,Object> claims = new HashMap<>();
//        at this point it is empty claims , but we  would build it
//        the key will ba a string and Object will differ
//        to build the token we use the jwts class to build our token

        return Jwts.builder()
                .claims()
                .add(claims)
                .subject(userName)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 60 * 60 * 10))
//                we  need to sign the token , when we say we need to generate a key
                .and().signWith(getKey()).compact();
    }


    public Key getKey(){

//        we need to convert the key into byte
//         the Decoder will convert you strings into bytes
        byte[] KeyByte = Decoders.BASE64.decode(secretKey);
//        hmacShakeyFor takes in a byte ,so we need to convert
//        There is an inbuilt method called Keys to generate one
        return Keys.hmacShaKeyFor( KeyByte);
    }
}
