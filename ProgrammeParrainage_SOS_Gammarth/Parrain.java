public class Parrain extends Personne {
    public static final int MAX = 100;
    private static int prochainId = 1;

    private int idParrain;
    private int nombreEnfantsParraines;
    private Enfant[] mesEnfants;

    public Parrain(String nom, String prenom, int age) {
        super(nom, prenom, age);
        this.idParrain = prochainId++;
        this.nombreEnfantsParraines = 0;
        this.mesEnfants = new Enfant[MAX];
    }

    public void ajouterEnfant(Enfant enfant) {
        if (enfant == null) {
            System.out.println("Impossible d'ajouter un enfant null.");
            return;
        }

        if (nombreEnfantsParraines < MAX) {
            mesEnfants[nombreEnfantsParraines] = enfant;
            nombreEnfantsParraines++;
        } else {
            System.out.println("Erreur : le parrain a atteint la limite de 100 enfants.");
        }
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("ID parrain : " + idParrain);
        System.out.println("Nombre d'enfants parraines : " + nombreEnfantsParraines);

        for (int i = 0; i < nombreEnfantsParraines; i++) {
            System.out.println("--- Enfant " + (i + 1) + " ---");
            mesEnfants[i].afficherInfos();
        }
    }

    public int getnbreEnfantsParraines() {
        return nombreEnfantsParraines;
    }

    public Enfant[] getMesEnfants() {
        return mesEnfants;
    }

    public int getIdParrain() {
        return idParrain;
    }
}
