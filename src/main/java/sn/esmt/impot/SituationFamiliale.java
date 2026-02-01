package sn.esmt.impot;

/**
 * Énumération représentant la situation familiale d'un employé.
 * Utilisée pour le calcul du nombre de parts fiscales.
 */
public enum SituationFamiliale {
    /**
     * Personne célibataire : 1,5 part de base
     */
    CELIBATAIRE(1.5),
    
    /**
     * Personne mariée : 2 parts de base
     */
    MARIE(2.0);

    private final double partsDeBase;

    /**
     * Constructeur de l'énumération.
     * @param partsDeBase Nombre de parts de base selon la situation
     */
    SituationFamiliale(double partsDeBase) {
        this.partsDeBase = partsDeBase;
    }

    /**
     * Retourne le nombre de parts de base.
     * @return Nombre de parts de base
     */
    public double getPartsDeBase() {
        return partsDeBase;
    }
}
