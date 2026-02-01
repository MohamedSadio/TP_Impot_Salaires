package sn.esmt.impot;

/**
 * Classe utilitaire pour calculer l'impôt sur le revenu des salariés.
 */
public class CalculateurImpot {
    
    // Constantes
    private static final double PARTS_PAR_ENFANT = 0.5;
    private static final double PLAFOND_PARTS = 5.0;
    private static final double TAUX_ABATTEMENT = 0.30; // 30%
    private static final double PLAFOND_ABATTEMENT = 300000.0;

    /**
     * Calcule le nombre de parts fiscales d'un employé.
     * Formule : Parts de base + (0.5 × nombre d'enfants), plafonné à 5
     * 
     * @param employe L'employé pour lequel calculer les parts
     * @return Le nombre de parts fiscales (plafonné à 5)
     */
    public static double calculerNombreParts(Employe employe) {
        double parts = employe.getSituationFamiliale().getPartsDeBase() 
                     + (employe.getNombreEnfants() * PARTS_PAR_ENFANT);
        
        // Application du plafond
        return Math.min(parts, PLAFOND_PARTS);
    }

    /**
     * Calcule l'abattement fiscal.
     * Formule : 30% du salaire brut, plafonné à 300 000 F
     * 
     * @param salaireBrut Le salaire brut de l'employé
     * @return Le montant de l'abattement
     */
    public static double calculerAbattement(double salaireBrut) {
        double abattement = salaireBrut * TAUX_ABATTEMENT;
        
        // Application du plafond
        return Math.min(abattement, PLAFOND_ABATTEMENT);
    }

    /**
     * Calcule le revenu imposable par part.
     * Formule : (Salaire brut - Abattement) / Nombre de parts
     * 
     * @param employe L'employé pour lequel calculer le revenu imposable
     * @return Le revenu imposable par part
     */
    public static double calculerRevenuImposable(Employe employe) {
        double salaireBrut = employe.getSalaireBrut();
        double abattement = calculerAbattement(salaireBrut);
        double nombreParts = calculerNombreParts(employe);
        
        return (salaireBrut - abattement) / nombreParts;
    }

    /**
     * Calcule le salaire net (après abattement).
     * Formule : Salaire brut - Abattement
     * 
     * @param employe L'employé pour lequel calculer le salaire net
     * @return Le salaire net
     */
    public static double calculerSalaireNet(Employe employe) {
        double salaireBrut = employe.getSalaireBrut();
        double abattement = calculerAbattement(salaireBrut);
        
        return salaireBrut - abattement;
    }

    /**
     * Génère un résumé complet du calcul fiscal pour un employé.
     * 
     * @param employe L'employé pour lequel générer le résumé
     * @return Une chaîne de caractères contenant le résumé
     */
    public static String genererResumeFiscal(Employe employe) {
        double nombreParts = calculerNombreParts(employe);
        double abattement = calculerAbattement(employe.getSalaireBrut());
        double salaireNet = calculerSalaireNet(employe);
        double revenuImposable = calculerRevenuImposable(employe);

        return String.format(
            "=== RÉSUMÉ FISCAL ===%n" +
            "Situation: %s avec %d enfant(s)%n" +
            "Salaire brut: %.2f F%n" +
            "Abattement (30%%): %.2f F%n" +
            "Salaire net: %.2f F%n" +
            "Nombre de parts: %.1f%n" +
            "Revenu imposable par part: %.2f F%n",
            employe.getSituationFamiliale(),
            employe.getNombreEnfants(),
            employe.getSalaireBrut(),
            abattement,
            salaireNet,
            nombreParts,
            revenuImposable
        );
    }
}
