package org.example.maven.Controllers;
import org.example.maven.Services.IBlocService;
import org.example.maven.entities.Bloc;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

    @RestController
    @RequestMapping("/bloc")
    public class BlocController {
        @Autowired
        private IBlocService blocService;

        @GetMapping
        public List<Bloc> getAll() {
            return blocService.retrieveBlocs();
        }

        @GetMapping("/{id}")
        public Bloc getById(@PathVariable long id) {
            return blocService.retrieveBloc(id);
        }

        @PostMapping
        public Bloc add(@RequestBody Bloc bloc) {
            return blocService.addBloc(bloc);
        }

        @PutMapping
        public Bloc update(@RequestBody Bloc bloc) {
            return blocService.updateBloc(bloc);
        }

        @DeleteMapping("/{id}")
        public void delete(@PathVariable long id) {
            blocService.removeBloc(id);
        }

}
