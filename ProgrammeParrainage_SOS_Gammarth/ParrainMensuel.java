public class ParrainMensuel extends Parrain {
    private double virementMensuel;

    public ParrainMensuel(String nom, String prenom, int age, double virementMensuel) {
        super(nom, prenom, age);
        if (virementMensuel < 0) {
            throw new IllegalArgumentException("Le virement mensuel doit etre positif ou nul.");
        }
        this.virementMensuel = virementMensuel;
    }

    public double calculerVirementTotal() {
        return getnbreEnfantsParraines() * virementMensuel;
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Virement mensuel par enfant : " + virementMensuel + " DT");
        System.out.println("Montant total des virements mensuels : "
                + calculerVirementTotal() + " DT");
    }

    public double getvirementMensuel() {
        return virementMensuel;
    }
}
