package org.example.maven.repositories;

import org.example.maven.entities.Chambre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> retrieveAllChambres();
    Chambre retrieveChambre (long idChambre);


}
