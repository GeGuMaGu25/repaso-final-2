package com.latamairlines.wallet.platform.u202216448;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class for the LATAM Corporate Wallet Platform application.
 *
 * <p>Initializes Spring Boot auto-configuration and JPA auditing infrastructure.</p>
 *
 * @author Gustavo Alonso Olivares Lao
 */
@EnableJpaAuditing
@SpringBootApplication
public class Eb7742u202216448Application {

    public static void main(String[] args) {
        SpringApplication.run(Eb7742u202216448Application.class, args);
    }

}
