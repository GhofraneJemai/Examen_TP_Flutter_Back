package org.isetn.RestControllers;

import org.isetn.entities.Classe;
import org.isetn.entities.Etudiant;
import org.isetn.entities.Note;
import org.isetn.repository.ClasseRepository;
import org.isetn.repository.EtudiantRepository;
import org.isetn.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/note")
@CrossOrigin("*")
public class NoteController {

    @Autowired
    private ClasseRepository classeRepository;
    @Autowired
    private NoteRepository noteRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;
    // --- Récupérer toutes les notes ---
    @GetMapping("/all")
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }

    // --- Récupérer les notes par étudiant ---
    @GetMapping("/byEtudiant")
    public List<Note> getNotesByEtudiant(@RequestParam Long etudiantId) {
        return noteRepository.findByEtudiant_Id(etudiantId);
    }

    // --- Ajouter une note ---
    @PostMapping("/add")
    public Note addNote(@RequestBody Note note) {
        return noteRepository.save(note);
    }

    // --- Mettre à jour une note ---
    @PutMapping("/update/{id}")
    public Note updateNote(@PathVariable Long id, @RequestBody Note noteDetails) {
        Note note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found with id " + id));

        note.setValeur(noteDetails.getValeur());
        note.setEtudiant(noteDetails.getEtudiant());
        note.setMatiere(noteDetails.getMatiere());

        return noteRepository.save(note);
    }

    // --- Supprimer une note ---
    @DeleteMapping("/delete")
    public void deleteNote(@RequestParam Long id) {
        noteRepository.deleteById(id);
    }
    
    
    @GetMapping("/classe/{idClasse}/moyenne")
    public Float moyenneClasse(@PathVariable Long idClasse) {

        Classe classe = classeRepository.findById(idClasse)
                .orElseThrow(() -> new RuntimeException("Classe introuvable"));

        List<Etudiant> etudiants = classe.getEtudiants();

        if (etudiants.isEmpty()) return 0f;

        float total = 0f;
        int count = 0;

        for (Etudiant e : etudiants) {

            Float moyenneEtud = noteRepository.moyenneEtudiant(e.getId());

            if (moyenneEtud != null) {
                total += moyenneEtud;
                count++;
            }
        }

        if (count == 0) return 0f;

        return total / count;
    }
    
    @GetMapping("/notes/bulletin/{idEtudiant}")
    public Map<String, Object> getBulletin(@PathVariable Long idEtudiant) {

        Etudiant e = etudiantRepository.findById(idEtudiant)
                .orElseThrow(() -> new RuntimeException("Étudiant introuvable"));

        List<Note> notes = noteRepository.findByEtudiant_Id(idEtudiant);

        float total = 0f;
        int count = notes.size();

        for (Note n : notes) total += n.getValeur();

        float moyenne = (count == 0 ? 0f : total / count);

        Map<String, Object> result = new HashMap<>();
        result.put("etudiant", e.getNom() + " " + e.getPrenom());
        result.put("notes", notes);
        result.put("moyenne", moyenne);

        return result;
    }
}
