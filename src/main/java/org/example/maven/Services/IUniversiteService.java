package org.example.maven.Services;
import org.example.maven.entities.Universite;
import java.util.List;
public interface IUniversiteService
{
    List<Universite> retrieveAllUniversities();
    Universite addUniversite(Universite u);
    Universite updateUniversite(Universite u);
    Universite retrieveUniversite(long idUniversite);
}
