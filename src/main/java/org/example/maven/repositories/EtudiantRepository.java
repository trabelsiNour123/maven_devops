package org.example.maven.repositories;
import org.example.maven.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    List<Etudiant> retrieveAllEtudiants();
    Etudiant retrieveEtudiant(long idEtudiant);
}
