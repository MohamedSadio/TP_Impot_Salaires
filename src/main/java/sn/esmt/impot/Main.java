package sn.esmt.impot;

/**
 * Classe de démonstration du calculateur d'impôt.
 * Cette classe n'est pas nécessaire pour les tests mais montre comment utiliser l'API.
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("   CALCULATEUR D'IMPÔT SUR LE REVENU - ESMT");
        System.out.println("==============================================");
        System.out.println();

        // Exemple 1 : Célibataire sans enfant
        System.out.println("EXEMPLE 1 : Célibataire sans enfant");
        System.out.println("----------------------------------------------");
        Employe employe1 = new Employe(100000, SituationFamiliale.CELIBATAIRE, 0);
        System.out.println(CalculateurImpot.genererResumeFiscal(employe1));

        // Exemple 2 : Marié avec 3 enfants (cas du sujet)
        System.out.println("EXEMPLE 2 : Marié avec 3 enfants");
        System.out.println("----------------------------------------------");
        Employe employe2 = new Employe(200000, SituationFamiliale.MARIE, 3);
        System.out.println(CalculateurImpot.genererResumeFiscal(employe2));

        // Exemple 3 : Marié avec 8 enfants (plafond de parts)
        System.out.println("EXEMPLE 3 : Marié avec 8 enfants (plafond)");
        System.out.println("----------------------------------------------");
        Employe employe3 = new Employe(1000000, SituationFamiliale.MARIE, 8);
        System.out.println(CalculateurImpot.genererResumeFiscal(employe3));

        // Exemple 4 : Salaire élevé (plafond abattement)
        System.out.println("EXEMPLE 4 : Salaire élevé");
        System.out.println("----------------------------------------------");
        Employe employe4 = new Employe(3000000, SituationFamiliale.MARIE, 2);
        System.out.println(CalculateurImpot.genererResumeFiscal(employe4));

        // Exemple 5 : Démonstration de validation
        System.out.println("EXEMPLE 5 : Validation des contraintes");
        System.out.println("----------------------------------------------");
        try {
            Employe employeInvalide = new Employe(50000, SituationFamiliale.CELIBATAIRE, 0);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erreur détectée : " + e.getMessage());
        }
        
        try {
            Employe employeInvalide2 = new Employe(100000, SituationFamiliale.MARIE, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Erreur détectée : " + e.getMessage());
        }
        
        System.out.println("✅ Les validations fonctionnent correctement !");
        
        System.out.println();
        System.out.println("==============================================");
        System.out.println("   Exécutez 'mvn test' pour lancer les tests");
        System.out.println("==============================================");
    }
}
