public class ProgrammeParrainage {
    public static void main(String[] args) {
        // Creation des parrains
        Parrain[] parrains = new Parrain[10];
        parrains[0] = new Parrain("Ali", "Ben Ali", 40);
        parrains[1] = new Parrain("Salah", "Ben Salah", 35);
        parrains[2] = new ParrainMensuel("Tounes", "Ben Tounes", 45, 100.0);

        // Creation des enfants
        Enfant[] enfants = new Enfant[1025];
        enfants[0] = new Enfant("Farah", "ben Farah", 10, "quatrieme annee");
        enfants[1] = new Enfant("Amel", "ben Amel", 12, "Sixieme annee");
        enfants[2] = new Enfant("Fedy", "Ben Fedy", 11, "Sixieme annee");
        enfants[3] = new Enfant("Sarra", "Ben Sarra", 9, "Troisieme annee");

        // (a) Ali Ben Ali parraine Farah
        parrains[0].ajouterEnfant(enfants[0]);

        // (b) Tounes Ben Tounes parraine Amel et Fedy
        parrains[2].ajouterEnfant(enfants[1]);
        parrains[2].ajouterEnfant(enfants[2]);

        // (c) Affichage du nombre total d'enfants parraines
        int totalEnfants = 0;
        for (int i = 0; i < parrains.length; i++) {
            if (parrains[i] != null) {
                totalEnfants += parrains[i].getnbreEnfantsParraines();
            }
        }
        System.out.println("Nombre total d'enfants parraines : " + totalEnfants);

        // (d) Affichage des enfants parraines en Sixieme annee
        System.out.println("\nEnfants parraines en Sixieme annee :");
        for (int i = 0; i < parrains.length; i++) {
            if (parrains[i] != null) {
                Enfant[] liste = parrains[i].getMesEnfants();
                for (int j = 0; j < parrains[i].getnbreEnfantsParraines(); j++) {
                    if (liste[j].getClasse().trim().equalsIgnoreCase("Sixieme annee")) {
                        liste[j].afficherInfos();
                        System.out.println("--------------------");
                    }
                }
            }
        }

        // (e) Montant total des virements mensuels de tous les parrains mensuels
        double totalVirements = 0;
        for (int i = 0; i < parrains.length; i++) {
            if (parrains[i] instanceof ParrainMensuel) {
                totalVirements += ((ParrainMensuel) parrains[i]).calculerVirementTotal();
            }
        }
        System.out.println("Montant total des virements mensuels : "
                + totalVirements + " DT");

        // Affichage des informations des parrains
        System.out.println("\n===== Informations des parrains =====");
        for (int i = 0; i < parrains.length; i++) {
            if (parrains[i] != null) {
                System.out.println("\n--------------------");
                parrains[i].afficherInfos();
            }
        }
    }
}
