package com.example.demotest;

import com.example.demotest.Entity.Etudiant;
import com.example.demotest.Repository.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemotestApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemotestApplication.class, args);
    }

    // ✅ Bean exécuté au démarrage (CommandLineRunner)
    @Bean
    CommandLineRunner start(EtudiantRepository etudiantRepository) {
        return args -> {
            etudiantRepository.save(new Etudiant(null, "Mohamed", 10, false));
            etudiantRepository.save(new Etudiant(null, "Sara", 12, true));
            etudiantRepository.save(new Etudiant(null, "Youssef", 8, false));

            System.out.println("✅ Étudiants insérés avec succès !");
            etudiantRepository.findAll().forEach(System.out::println);
        };
    }
}
