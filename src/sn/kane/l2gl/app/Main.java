package sn.kane.l2gl.app;

import sn.kane.l2gl.app.model.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== TEST PERSONNE ===");

        Personne p = new Etudiant("Ali", "ali@mail.com", "2024-001");

        System.out.println(p.identite());

        System.out.println("\n=== TEST CARTE ===");

        System.out.println(p.carte());



        System.out.println("\n=== TEST AFFICHABLE ===");

        ModuleCours m1 = new ModuleCours("JAVA101", "Programmation Java");
        ModuleCours m2 = new ModuleCours("ALGO201", "Algorithmique");

        Etudiant e1 = new Etudiant("Khadija", "khadija@mail.com", "2024-002");

        Affichable[] elements = new Affichable[3];

        elements[0] = m1;
        elements[1] = m2;
        elements[2] = e1;

        for (int i = 0; i < elements.length; i++) {

            System.out.println(elements[i].afficher());

        }



        System.out.println("\n=== TEST NOTES ===");

        Note n1 = new Note(e1, m1, 8);
        Note n2 = new Note(e1, m2, 13);
        Note n3 = new Note(e1, m1, 16);

        System.out.println("Note 1 validée : " + n1.estValidee());
        System.out.println("Mention : " + n1.mention());

        System.out.println("Note 2 validée : " + n2.estValidee());
        System.out.println("Mention : " + n2.mention());

        System.out.println("Note 3 validée : " + n3.estValidee());
        System.out.println("Mention : " + n3.mention());



        System.out.println("\n=== TEST EQUALS ===");

        Etudiant e2 = new Etudiant("Khadija", "khadija@mail.com", "2024-002");

        System.out.println("Même objet ? " + (e1 == e2));
        System.out.println("Même identité ? " + e1.equals(e2));



        System.out.println("\n=== TEST DUO GENERIQUE ===");

        Duo<ModuleCours, Double> d1 = new Duo<>(m1, 15.5);

        Duo<String, Etudiant> d2 = new Duo<>("clé", e1);

        System.out.println(d1);
        System.out.println(d2);



        System.out.println("\n=== TEST INDEXOF ===");

        String[] noms = {"Ali", "Moussa", "Fatou"};

        int index = TableauxUtils.indexOf(noms, "Moussa");

        System.out.println("Index de Moussa : " + index);



        System.out.println("\n=== TEST REGISTRE ETUDIANTS ===");

        Registre<Etudiant> registreEtudiants = new Registre<>(10);

        registreEtudiants.ajouter(e1);
        registreEtudiants.ajouter(new Etudiant("Fatou", "fatou@mail.com", "2024-003"));

        System.out.println("Taille registre : " + registreEtudiants.taille());

        Etudiant recherche = registreEtudiants.chercherParId("2024-002");

        if (recherche != null) {

            System.out.println("Etudiant trouvé : " + recherche.identite());

        }



        System.out.println("\n=== TEST REGISTRE MODULES ===");

        Registre<ModuleCours> registreModules = new Registre<>(10);

        registreModules.ajouter(m1);
        registreModules.ajouter(m2);

        ModuleCours mod = registreModules.chercherParId("JAVA101");

        if (mod != null) {

            System.out.println("Module trouvé : " + mod.afficher());

        }

    }
}