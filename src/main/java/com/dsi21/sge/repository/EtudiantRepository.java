package com.dsi21.sge.repository;

import com.dsi21.sge.model.Etudiant;
import com.dsi21.sge.model.Module;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {
    List<Etudiant> findByGroupe(String groupe);
    List<Etudiant> findByNomContainingIgnoreCase(String nom);
    List<Etudiant> findByMoyenneGreaterThanEqual (double seuil);
    List<Etudiant> findByModule(Module module);

    @Query("select e from Etudiant e where e.moyenne>= :seuil "+ "order by e.moyenne DESC")
    List<Etudiant> findMeilleurs (@Param("seuil") double seuil);



}
