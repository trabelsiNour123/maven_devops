package org.example.maven.Controllers;
import org.example.maven.entities.Chambre;
import org.example.maven.Services.IChambreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/chambre")
public class ChambreController {

    @Autowired
    private IChambreService chambreService;
    @GetMapping
    public List<Chambre> getAllChambres() {
        return chambreService.retrieveAllChambres();
    }
    @GetMapping("/{id}")
    public Chambre getChambreById(@PathVariable long id) {
        return chambreService.retrieveChambre(id);
    }
    @PostMapping
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }
    @PutMapping
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }
    @DeleteMapping("/{id}")
    public void deleteChambre(@PathVariable long id) {
        chambreService.removeChambre(id);
    }
}