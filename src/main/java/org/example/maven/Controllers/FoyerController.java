package org.example.maven.Controllers;
import org.example.maven.entities.Foyer;
import org.example.maven.Services.IFoyerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/foyer")
    public class FoyerController {

        @Autowired
        private IFoyerService foyerService;
        @GetMapping
        public List<Foyer> getAllFoyers() {
            return foyerService.retrieveAllFoyers();
        }
        @GetMapping("/{id}")
        public Foyer getFoyerById(@PathVariable long id) {
            return foyerService.retrieveFoyer(id);
        }
        @PostMapping
        public Foyer addFoyer(@RequestBody Foyer foyer) {
            return foyerService.addFoyer(foyer);
        }
        @PutMapping
        public Foyer updateFoyer(@RequestBody Foyer foyer) {
            return foyerService.updateFoyer(foyer);
        }

        @DeleteMapping("/{id}")
        public void deleteFoyer(@PathVariable long id) {
            foyerService.removeFoyer(id);
    }
}
