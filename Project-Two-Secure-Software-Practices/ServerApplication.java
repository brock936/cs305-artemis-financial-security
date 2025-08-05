package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(ServerApplication.class, args);
    }
}

@RestController
class ServerController {
    @RequestMapping("/hash")
    public String myHash() {
        String data = "Hello World Check Sum!";
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(data.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                hexString.append(String.format("%02x", b));
            }

            return "<p>Developer: Burak Tutkavul</p>"
            + "<p>Data: " + data + "</p>"
            + "<p>Hash algorithm: SHA-256</p>"
            + "<p>Checksum value: " + hexString.toString() + "</p>";
        } catch (NoSuchAlgorithmException e) {
            return "Error generating checksum.";
        }
    }
}

//FIXED: Add route to enable check sum return of static data example:  String data = "Hello World Check Sum!";