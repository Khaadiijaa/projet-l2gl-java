package sn.kane.l2gl.app.model;

import java.util.Objects;

public final class Etudiant extends Personne implements Affichable, Identifiable {

    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {

        super(nom, email);

        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Matricule invalide");
        }

        this.matricule = matricule;
    }

    public String getMatricule() {
        return matricule;
    }

    @Override
    public String role() {
        return "ETUDIANT";
    }

    @Override
    public String identite() {
        return super.identite() + " - Matricule: " + matricule;
    }

    public String identite(String prefixe) {
        return prefixe + " " + identite();
    }

    @Override
    public String afficher() {
        return matricule + " - " + getNom();
    }

    @Override
    public String identifiant() {
        return matricule;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (!(o instanceof Etudiant)) return false;

        Etudiant e = (Etudiant) o;

        return Objects.equals(matricule, e.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }
}