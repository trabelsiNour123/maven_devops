package org.example.maven.Controllers;
import org.example.maven.entities.Universite;
import org.example.maven.Services.IUniversiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/universite")
    public class UniversiteController {

        @Autowired
        private IUniversiteService universiteService;
        @GetMapping
        public List<Universite> getAllUniversites() {
            return universiteService.retrieveAllUniversities();
        }
        @GetMapping("/{id}")
        public Universite getUniversiteById(@PathVariable long id) {
            return universiteService.retrieveUniversite(id);
        }
        @PostMapping
        public Universite addUniversite(@RequestBody Universite universite) {
            return universiteService.addUniversite(universite);
        }
        @PutMapping
        public Universite updateUniversite(@RequestBody Universite universite) {
            return universiteService.updateUniversite(universite);
        }
        @DeleteMapping("/{id}")
        public void deleteUniversite(@PathVariable long id) {

        }

}
