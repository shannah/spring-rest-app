package com.example.springrestapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringRestAppApplication {

    public static void main(String[] args) {
        String mode = System.getProperty("jdeploy.mode", "gui");

        if ("gui".equals(mode)) {
            javax.swing.SwingUtilities.invokeLater(() -> {
                javax.swing.JOptionPane.showMessageDialog(
                    null,
                    "Spring REST App v1.0\n\nThis is a REST service.\n"
                        + "Use 'spring-rest-app service start' to start the service.",
                    "About Spring REST App",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE
                );
                System.exit(0);
            });
            return;
        }

        SpringApplication.run(SpringRestAppApplication.class, args);
    }
}
