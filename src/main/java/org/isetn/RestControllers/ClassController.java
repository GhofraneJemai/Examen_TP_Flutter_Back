package org.isetn.RestControllers;

import java.util.List;

import org.isetn.entities.Classe;
import org.isetn.entities.Etudiant;
import org.isetn.repository.ClasseRepository;
import org.isetn.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("class")

public class ClassController {
	@Autowired
	private ClasseRepository classeRepository;
	
	@Autowired
	private NoteRepository noteRepository;

	@PostMapping("/add")
	public Classe add(@RequestBody Classe classe) {
		System.out.println(classe.toString());
		return classeRepository.save(classe);
	}

	@GetMapping("/all")
	public List<Classe> getAll() {
		return classeRepository.findAll();
	}
	
	
	@GetMapping("/{id}")
    public Classe getClasseById(@PathVariable("id") Long id) {
        return classeRepository.findById(id).get();
    }
	
	@DeleteMapping("/delete")
	public void delete(@Param("id") Long id)
	{
		Classe c =  classeRepository.findById(id).get();
		classeRepository.delete(c);
	}
	
	@PutMapping("/update")
	public Classe update(@RequestBody Classe classe) {
		return classeRepository.save(classe);
	}
	@GetMapping("/byDepartement")
	public List<Classe> getClassesByDepartement(@RequestParam Long deptId) {
	    return classeRepository.findByDepartementId(deptId);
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
}

