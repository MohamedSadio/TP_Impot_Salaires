package sn.esmt.impot;

/**
 * Classe représentant un employé avec ses informations fiscales.
 */
public class Employe {
    private double salaireBrut;
    private SituationFamiliale situationFamiliale;
    private int nombreEnfants;

    // Constantes pour les limites de salaire
    public static final double SALAIRE_MINIMUM = 60000.0;
    public static final double SALAIRE_MAXIMUM = 3000000.0;

    /**
     * Constructeur de la classe Employe.
     * 
     * @param salaireBrut Salaire brut de l'employé
     * @param situationFamiliale Situation familiale (CELIBATAIRE ou MARIE)
     * @param nombreEnfants Nombre d'enfants à charge
     * @throws IllegalArgumentException si les paramètres sont invalides
     */
    public Employe(double salaireBrut, SituationFamiliale situationFamiliale, int nombreEnfants) {
        if (salaireBrut < SALAIRE_MINIMUM || salaireBrut > SALAIRE_MAXIMUM) {
            throw new IllegalArgumentException(
                "Le salaire doit être entre " + SALAIRE_MINIMUM + " et " + SALAIRE_MAXIMUM
            );
        }
        if (nombreEnfants < 0) {
            throw new IllegalArgumentException("Le nombre d'enfants ne peut pas être négatif");
        }
        if (situationFamiliale == null) {
            throw new IllegalArgumentException("La situation familiale ne peut pas être nulle");
        }

        this.salaireBrut = salaireBrut;
        this.situationFamiliale = situationFamiliale;
        this.nombreEnfants = nombreEnfants;
    }

    // Getters
    public double getSalaireBrut() {
        return salaireBrut;
    }

    public SituationFamiliale getSituationFamiliale() {
        return situationFamiliale;
    }

    public int getNombreEnfants() {
        return nombreEnfants;
    }

    // Setters
    public void setSalaireBrut(double salaireBrut) {
        if (salaireBrut < SALAIRE_MINIMUM || salaireBrut > SALAIRE_MAXIMUM) {
            throw new IllegalArgumentException(
                "Le salaire doit être entre " + SALAIRE_MINIMUM + " et " + SALAIRE_MAXIMUM
            );
        }
        this.salaireBrut = salaireBrut;
    }

    public void setSituationFamiliale(SituationFamiliale situationFamiliale) {
        if (situationFamiliale == null) {
            throw new IllegalArgumentException("La situation familiale ne peut pas être nulle");
        }
        this.situationFamiliale = situationFamiliale;
    }

    public void setNombreEnfants(int nombreEnfants) {
        if (nombreEnfants < 0) {
            throw new IllegalArgumentException("Le nombre d'enfants ne peut pas être négatif");
        }
        this.nombreEnfants = nombreEnfants;
    }

    @Override
    public String toString() {
        return "Employe{" +
                "salaireBrut=" + salaireBrut +
                ", situationFamiliale=" + situationFamiliale +
                ", nombreEnfants=" + nombreEnfants +
                '}';
    }
}
