package org.isetn;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.isetn.entities.ClassMat;
import org.isetn.entities.Classe;
import org.isetn.entities.Etudiant;
import org.isetn.entities.Formation;
import org.isetn.entities.Matiere;
import org.isetn.entities.User;
import org.isetn.entities.Departement;
import org.isetn.repository.ClasseRepository;
import org.isetn.repository.ClassMatRepository;
import org.isetn.repository.EtudiantRepository;
import org.isetn.repository.FormationRepository;
import org.isetn.repository.MatiereRepository;
import org.isetn.repository.UserRepository;
import org.isetn.repository.DepartementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

@SpringBootApplication
public class ScolA7Application implements CommandLineRunner {

    @Autowired
    private FormationRepository formationRepository;

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private MatiereRepository matiereRepository;

    @Autowired
    private ClassMatRepository classMatRepository;  

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartementRepository departementRepository;

    @Autowired
    private RepositoryRestConfiguration repositoryRestConfiguration;

    public static void main(String[] args) {
        SpringApplication.run(ScolA7Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        // Créer les formations
        Formation f1 = formationRepository.save(new Formation(null,"Oracle",100,null));
        Formation f2 = formationRepository.save(new Formation(null,"J2EE",10,null));
        Formation f3 = formationRepository.save(new Formation(null,"Angular",120,null));

        // Créer les départements
        Departement d1 = departementRepository.save(new Departement(null, "IT", null));
        Departement d2 = departementRepository.save(new Departement(null, "SEG", null));

        // Créer les matières
        Matiere m1 = matiereRepository.save(new Matiere(null, "Mathématiques", "Cours de mathématiques", null));
        Matiere m2 = matiereRepository.save(new Matiere(null, "Informatique", "Cours d'informatique", null));
        Matiere m3 = matiereRepository.save(new Matiere(null, "AFCP", "TP Atelier Framework Cross Plateforme", null));



        Classe c1 = classeRepository.save(new Classe("DSI31", 27, Arrays.asList(m1, m2), d1));
        Classe c2 = classeRepository.save(new Classe("DSI32", 25, Arrays.asList(m2, m3), d1));
        Classe c3 = classeRepository.save(new Classe("DSI32", 25, Arrays.asList(m2, m3), d1));
        Classe c4 = classeRepository.save(new Classe("COM31", 20, Arrays.asList(m1, m3), d2));

        // Créer ClassMat avec coefficients
        ClassMat cm1 = new ClassMat(null, c1, m1, 2.0f, 30.0f);
        ClassMat cm2 = new ClassMat(null, c1, m2, 1.5f, 20.0f);
        classMatRepository.saveAll(Arrays.asList(cm1, cm2));

        ClassMat cm3 = new ClassMat(null, c2, m2, 2.0f, 45.0f);
        ClassMat cm4 = new ClassMat(null, c2, m3, 2.0f, 22.5f);
        classMatRepository.saveAll(Arrays.asList(cm3, cm4));

        ClassMat cm5 = new ClassMat(null, c4, m1, 2.0f, 22.5f);
        ClassMat cm6 = new ClassMat(null, c4, m3, 3.0f, 22.5f);
        classMatRepository.saveAll(Arrays.asList(cm5, cm6));

        // Créer l'utilisateur admin
        userRepository.save(new User(null,"admin@gmail.com","admin"));

        SimpleDateFormat fdate = new SimpleDateFormat("dd-MM-yyyy"); 

        // Créer les étudiants avec classe, formation et département
        Etudiant e1 = new Etudiant(null, "Ali", "Ben Ali", fdate.parse("10-03-2021"), null, c1, d1);
        Etudiant e2 = new Etudiant(null, "Mohamed", "Ben Mohamed", fdate.parse("01-04-2010"), null, c1, d1);
        Etudiant e3 = new Etudiant(null, "Amin", "Ben Mahmoud", fdate.parse("19-07-2015"), null, c1, d1);
        Etudiant e4 = new Etudiant(null, "Samia", "Ben Ahmed", fdate.parse("26-10-2014"), null, c3, d1);

        Etudiant e5 = new Etudiant(null, "Sara", "Ben Sara", fdate.parse("12-02-2016"), null, c2, d1);
        Etudiant e6 = new Etudiant(null, "Youssef", "Ben Youssef", fdate.parse("23-08-2017"), null, c2, d1);
        Etudiant e7 = new Etudiant(null, "Rania", "Ben Rania", fdate.parse("05-05-2015"), null, c2, d1);
        Etudiant e8 = new Etudiant(null, "Karim", "Ben Karim", fdate.parse("14-11-2013"), null, c3, d1);

        Etudiant e9 = new Etudiant(null, "Foulen1", "Ben Foulen1", fdate.parse("11-02-2018"), null, c3, d2);
        Etudiant e10 = new Etudiant(null, "Foulen2", "Ben Foulen2", fdate.parse("07-09-2017"), null, c4, d2);
        Etudiant e11 = new Etudiant(null, "Foulen3", "Ben Foulen3", fdate.parse("30-06-2016"), null, c4, d2);
        Etudiant e12 = new Etudiant(null, "Foulen4", "Ben Foulen4", fdate.parse("22-12-2015"), null, c4, d2);

        etudiantRepository.saveAll(Arrays.asList(
            e1, e2, e3, e4,
            e5, e6, e7, e8,
            e9, e10, e11, e12
        ));
    }
}
