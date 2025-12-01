package org.example.maven.Services;

import org.example.maven.entities.Chambre;
import java.util.List;
public interface IChambreService {
    List<Chambre> retrieveAllChambres();
    Chambre  addChambre(Chambre c);
    Chambre updateChambre (Chambre  c);
    Chambre retrieveChambre (long idChambre);
    void removeChambre(long idChambre);
}
