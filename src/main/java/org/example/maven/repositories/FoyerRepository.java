package org.example.maven.repositories;
import org.example.maven.entities.Foyer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FoyerRepository extends JpaRepository<Foyer, Long> {
    List<Foyer> retrieveAllFoyers();
    Foyer retrieveFoyer(long idFoyer);
}