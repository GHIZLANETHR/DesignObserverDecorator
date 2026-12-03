package org.ghizlane.composite;

public class MainComposite {

    public static void main(String[] args) {

        // Création des fichiers
        Component file1 = new Leaf("cours.pdf");
        Component file2 = new Leaf("exercice.java");
        Component file3 = new Leaf("rapport.docx");

        // Création d'un dossier
        Composite documents = new Composite("Documents");

        documents.add(file1);
        documents.add(file2);

        // Création d'un sous-dossier
        Composite projects = new Composite("Projects");

        projects.add(file3);

        // Ajouter le sous-dossier
        documents.add(projects);

        // Affichage de toute l'arborescence
        documents.showDetails();
    }
}