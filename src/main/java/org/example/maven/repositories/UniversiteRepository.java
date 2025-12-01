package org.example.maven.repositories;

import org.example.maven.entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    List<Universite> retrieveAllUniversities();
    Universite retrieveUniversite (long idUniversite);
}
