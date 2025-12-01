package org.example.maven.repositories;
import org.example.maven.entities.Bloc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long> {


    List<Bloc> retrieveBlocs();
    Bloc retrieveBloc(long idBloc);


}