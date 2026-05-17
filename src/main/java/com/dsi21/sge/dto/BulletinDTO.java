package com.dsi21.sge.dto;

import com.dsi21.sge.model.Etudiant;
import com.dsi21.sge.model.Note;

import java.util.List;

public class BulletinDTO {
    private Etudiant etudiant;
    private List<Note> notes;
    private double moyenneGenerale;
    private String mention;
    private boolean admis;

    public BulletinDTO(){}

    public BulletinDTO(Etudiant e,List<Note> n,double mg,String m,boolean a) {
        this.etudiant = e;
        this.notes = n;
        this.moyenneGenerale = mg;
        this.mention = m;
        this.admis = a;
    }
    public void setEtudiant(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    public double getMoyenneGenerale() {
        return moyenneGenerale;
    }

    public void setMoyenneGenerale(double moyenneGenerale) {
        this.moyenneGenerale = moyenneGenerale;
    }

    public String getMention() {
        return mention;
    }

    public void setMention(String mention) {
        this.mention = mention;
    }

    public boolean isAdmis() {
        return admis;
    }

    public void setAdmis(boolean admis) {
        this.admis = admis;
    }

}
