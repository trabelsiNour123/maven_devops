package org.example.maven.Services;
import org.example.maven.entities.Bloc;
import org.example.maven.repositories.BlocRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BlocServiceImpl implements IBlocService {
    @Autowired
    private BlocRepository blocRepository;
    @Override
    public List<Bloc> retrieveBlocs() {
        return blocRepository.findAll();
    }
    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }
    @Override
    public Bloc retrieveBloc(long idBloc) {
        return blocRepository.findById(idBloc).orElse(null);
    }
    @Override
    public void removeBloc(long idBloc) {
        blocRepository.deleteById(idBloc);
    }
}