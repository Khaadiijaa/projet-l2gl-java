package sn.kane.l2gl.app.model;

public abstract class Personne {

    private final String nom;
    private final String email;

    public Personne(String nom, String email) {

        if (nom == null || nom.isEmpty()) {
            throw new IllegalArgumentException("Nom invalide");
        }

        if (email == null || email.isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }

        this.nom = nom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public abstract String role();

    public String identite() {
        return nom + " (" + email + ")";
    }

    public final String carte() {

        return "ROLE: " + role()
                + "\nIDENTITE: " + identite()
                + "\nCONTACT: " + email;
    }
}