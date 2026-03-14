package sn.kane.l2gl.app.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;

    @SuppressWarnings("unchecked")
    public Registre(int capacite) {

        if (capacite <= 0) {
            throw new IllegalArgumentException("Capacite invalide");
        }

        elements = (T[]) new Identifiable[capacite];
        taille = 0;
    }

    public void ajouter(T e) {

        if (e == null) {
            throw new IllegalArgumentException("Element null");
        }

        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(e.identifiant())) {
                throw new IllegalArgumentException("Doublon d'identite interdit");
            }
        }

        elements[taille++] = e;
    }

    public T chercherParId(String id) {

        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(id)) {
                return elements[i];
            }
        }

        return null;
    }

    public int taille() {
        return taille;
    }
}