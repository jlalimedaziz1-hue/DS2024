public class Enfant extends Personne {
    private static int prochainId = 1;

    private int idEnfant;
    private String classe;

    // Constructeur qui initialise les attributs de Personne
    public Enfant(String nom, String prenom, int age) {
        this(nom, prenom, age, "Non precise");
    }

    // Constructeur qui initialise tous les attributs
    public Enfant(String nom, String prenom, int age, String classe) {
        super(nom, prenom, age);
        this.idEnfant = prochainId++;
        this.classe = classe;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("ID enfant : " + idEnfant);
        System.out.println("Classe scolaire : " + classe);
    }

    public String getClasse() {
        return classe;
    }
}
