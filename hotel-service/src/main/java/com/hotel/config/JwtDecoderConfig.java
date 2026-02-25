//package com.hotel.config;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.oauth2.jwt.JwtDecoder;
//import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
//
//import java.security.KeyFactory;
//import java.security.PublicKey;
//import java.security.spec.X509EncodedKeySpec;
//import java.util.Base64;
//
//@Configuration
//public class JwtDecoderConfig {
//
//    @Bean
//    public JwtDecoder jwtDecoder() throws Exception {
//        String publicKeyPEM = "-----BEGIN PUBLIC KEY-----\n" +
//                "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA2F/toBmZQsw4rA6tDaip\n" +
//                "CLqr0+GRjWM/ohSLASuh5HZTaanO51y4fxTNHYe907FQUnCFOwLVFivjip0GQPYL\n" +
//                "ua52XQfqsf7qnjnLT8yg2jLWwFUS5T6oYMLNOlQlSFovBdqxxQwr8n4YB8KH4tge\n" +
//                "5QjNnnT00gRp46u/7+LnuGnrV8UWTyFvs38d6tvt2lzqEUrTYkphk1xV40RtXEM+\n" +
//                "uq6VAe8YnXeVOnM63gwEZU5UxUuwFMCTX+MuVll7hM7HpnphptRildP2K2aofatr\n" +
//                "2Wv5AUQQxqAtE216kfizlosVFg0gyjKLSdcrlSZBFL3+szF15SKEfw8F6T2Cr8x4\n" +
//                "IwIDAQAB\n" +
//                "-----END PUBLIC KEY-----";
//
//        // Parse PEM to PublicKey
//        String publicKeyContent = publicKeyPEM
//                .replace("-----BEGIN PUBLIC KEY-----", "")
//                .replace("-----END PUBLIC KEY-----", "")
//                .replaceAll("\\s", "");
//
//        byte[] decodedKey = Base64.getDecoder().decode(publicKeyContent);
//        X509EncodedKeySpec keySpec = new X509EncodedKeySpec(decodedKey);
//        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
//        PublicKey publicKey = keyFactory.generatePublic(keySpec);
//
//        return NimbusJwtDecoder.withPublicKey((java.security.interfaces.RSAPublicKey) publicKey).build();
//    }
//
//
//
//}
