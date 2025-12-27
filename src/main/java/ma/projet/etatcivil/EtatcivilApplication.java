package ma.projet.etatcivil;

import ma.projet.etatcivil.entities.Compte;
import ma.projet.etatcivil.entities.TypeCompte;
import ma.projet.etatcivil.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class EtatcivilApplication {

    public static void main(String[] args) {
        SpringApplication.run(EtatcivilApplication.class, args);
    }

    // Initialisation des comptes H2 au démarrage
    @Bean
    CommandLineRunner start(CompteRepository compteRepository) {
        return args -> {
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE));

            // Affichage dans la console pour vérification
            compteRepository.findAll().forEach(c -> System.out.println(c));
        };
    }
}
