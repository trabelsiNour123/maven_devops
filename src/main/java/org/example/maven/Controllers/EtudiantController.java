package org.example.maven.Controllers;
import org.example.maven.entities.Etudiant;
import org.example.maven.Services.IEtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/etudiant")
public class EtudiantController {
    @Autowired
    private IEtudiantService etudiantService;
    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantService.retrieveAllEtudiants();
    }
    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable long id) {
        return etudiantService.retrieveEtudiant(id);
    }
    @PostMapping
    public Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant); // save fait add + update
    }
    @PostMapping("/batch")
    public List<Etudiant> addEtudiants(@RequestBody List<Etudiant> etudiants) {
        return etudiantService.addEtudiants(etudiants);
    }
    @PutMapping
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }
    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable long id) {
        etudiantService.removeEtudiant(id);
    }
}