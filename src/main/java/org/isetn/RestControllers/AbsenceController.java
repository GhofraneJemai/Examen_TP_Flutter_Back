package org.isetn.RestControllers;

import java.time.LocalDate;
import java.util.List;

import org.isetn.entities.Absence;
import org.isetn.entities.Etudiant;
import org.isetn.entities.Matiere;
import org.isetn.repository.AbsenceRepository;
import org.isetn.repository.EtudiantRepository;
import org.isetn.repository.MatiereRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("absence")
public class AbsenceController {

    @Autowired
    private AbsenceRepository absenceRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private MatiereRepository matiereRepository;

    // Ajouter une absence
    @PostMapping("/add")
    public Absence add(@RequestBody AbsenceRequest request) {
        if (request.getNce() == null || request.getCodMat() == null) {
            throw new RuntimeException("L'ID de l'étudiant ou de la matière est null !");
        }

        Etudiant etu = etudiantRepository.findById(request.getNce())
                .orElseThrow(() -> new RuntimeException("Etudiant non trouvé !"));

        Matiere mat = matiereRepository.findById(request.getCodMat())
                .orElseThrow(() -> new RuntimeException("Matiere non trouvée !"));

        Absence absence = new Absence(etu, mat, request.getDateA(), request.getNha());
        return absenceRepository.save(absence);
    }


    // Lister toutes les absences
    @GetMapping("/all")
    public List<Absence> getAll() {
        return absenceRepository.findAll();
    }

    // Supprimer une absence
    @DeleteMapping("/delete")
    public void delete(@RequestParam Long id) {
        Absence a = absenceRepository.findById(id).orElseThrow(() -> new RuntimeException("Absence non trouvée"));
        absenceRepository.delete(a);
    }

    // Mettre à jour une absence
    @PutMapping("/update")
    public Absence update(@RequestBody AbsenceRequest request) {

        if (request.getId() == null) {
            throw new RuntimeException("L'ID de l'absence est requis pour la mise à jour !");
        }

        Absence a = absenceRepository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Absence non trouvée"));

        if (request.getNce() == null || request.getCodMat() == null) {
            throw new RuntimeException("L'ID de l'étudiant et de la matière sont requis !");
        }

        Etudiant etu = etudiantRepository.findById(request.getNce())
                .orElseThrow(() -> new RuntimeException("Etudiant non trouvé"));

        Matiere mat = matiereRepository.findById(request.getCodMat())
                .orElseThrow(() -> new RuntimeException("Matiere non trouvée"));

        a.setEtudiant(etu);
        a.setMatiere(mat);
        a.setDateA(request.getDateA());
        a.setNha(request.getNha());

        return absenceRepository.save(a);
    }

}
