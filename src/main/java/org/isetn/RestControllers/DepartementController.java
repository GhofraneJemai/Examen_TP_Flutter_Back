package org.isetn.RestControllers;

import org.isetn.entities.Classe;
import org.isetn.entities.Departement;
import org.isetn.repository.DepartementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departement")
@CrossOrigin(origins = "*") // autorise Flutter à appeler depuis localhost
public class DepartementController {

    @Autowired
    private DepartementRepository departementRepository;

    // Récupérer tous les départements
    @GetMapping("/all")
    public List<Departement> getAllDepartements() {
        return departementRepository.findAll();
    }

    // Récupérer toutes les classes d'un département
    @GetMapping("/classes")
    public List<Classe> getClassesByDepartement(@RequestParam Long deptId) {
        return departementRepository.findById(deptId)
                .map(d -> d.getClasses()) // ou tu peux utiliser classeRepository.findByDepartementId(deptId)
                .orElseThrow(() -> new RuntimeException("Département introuvable"));
    }
}
