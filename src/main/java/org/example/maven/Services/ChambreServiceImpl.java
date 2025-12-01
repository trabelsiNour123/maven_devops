package org.example.maven.Services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.example.maven.entities.Chambre;
import org.example.maven.repositories.ChambreRepository;
import java.util.List;

@Service
public class ChambreServiceImpl implements IChambreService {
    @Autowired
    private ChambreRepository chambreRepository;
    @Override
    public List<Chambre> retrieveAllChambres() {
        return chambreRepository.findAll();
    }
    @Override
    public Chambre addChambre(Chambre c) {
        return chambreRepository.save(c);
    }
    @Override
    public Chambre updateChambre(Chambre c) {
        return chambreRepository.save(c);
    }
    @Override
    public Chambre retrieveChambre(long idChambre) {
        return chambreRepository.findById(idChambre).orElse(null);
    }
    @Override
    public void removeChambre(long idChambre) {
        chambreRepository.deleteById(idChambre);
    }
}
