package sn.esmt.impot;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de tests pour le CalculateurImpot.
 * Utilise des tests paramétrés avec @CsvSource pour valider différents scénarios.
 */
class CalculateurImpotTest {

    // ===============================================
    // TESTS PARAMÉTRÉS POUR LE NOMBRE DE PARTS
    // ===============================================

    /**
     * Test du calcul du nombre de parts fiscales.
     * Format CSV: "SITUATION_FAMILIALE, NOMBRE_ENFANTS, PARTS_ATTENDUES"
     */
    @ParameterizedTest(name = "Test #{index}: {0} avec {1} enfant(s) = {2} parts")
    @CsvSource({
        "CELIBATAIRE, 0, 1.5",   // Célibataire sans enfant
        "CELIBATAIRE, 1, 2.0",   // Célibataire 1 enfant
        "CELIBATAIRE, 2, 2.5",   // Célibataire 2 enfants
        "CELIBATAIRE, 3, 3.0",   // Célibataire 3 enfants
        "MARIE, 0, 2.0",         // Marié sans enfant
        "MARIE, 1, 2.5",         // Marié 1 enfant
        "MARIE, 2, 3.0",         // Marié 2 enfants
        "MARIE, 3, 3.5",         // Marié 3 enfants
        "MARIE, 6, 5.0",         // Marié 6 enfants (plafond)
        "MARIE, 8, 5.0",         // Marié 8 enfants (plafond)
        "CELIBATAIRE, 7, 5.0"    // Célibataire 7 enfants (plafond)
    })
    void testCalculerNombreParts(SituationFamiliale situation, int nombreEnfants, double partsAttendues) {
        // Arrange
        Employe employe = new Employe(100000, situation, nombreEnfants);

        // Act
        double partsCalculees = CalculateurImpot.calculerNombreParts(employe);

        // Assert
        assertEquals(partsAttendues, partsCalculees, 0.01, 
            String.format("Erreur pour %s avec %d enfant(s)", situation, nombreEnfants));
    }

    // ===============================================
    // TESTS PARAMÉTRÉS POUR L'ABATTEMENT
    // ===============================================

    /**
     * Test du calcul de l'abattement fiscal.
     * Format CSV: "SALAIRE_BRUT, ABATTEMENT_ATTENDU"
     */
    @ParameterizedTest(name = "Test #{index}: Salaire {0} → Abattement {1}")
    @CsvSource({
        "60000, 18000",          // Salaire minimum: 30% = 18000
        "100000, 30000",         // 30% = 30000
        "500000, 150000",        // 30% = 150000
        "1000000, 300000",       // 30% = 300000 (plafond atteint)
        "2000000, 300000",       // 30% serait 600000, mais plafonné à 300000
        "3000000, 300000"        // 30% serait 900000, mais plafonné à 300000
    })
    void testCalculerAbattement(double salaireBrut, double abattementAttendu) {
        // Act
        double abattementCalcule = CalculateurImpot.calculerAbattement(salaireBrut);

        // Assert
        assertEquals(abattementAttendu, abattementCalcule, 0.01,
            String.format("Erreur pour le salaire %.2f", salaireBrut));
    }

    // ===============================================
    // TESTS PARAMÉTRÉS POUR LE REVENU IMPOSABLE
    // ===============================================

    /**
     * Test du calcul du revenu imposable par part.
     * Format CSV: "SALAIRE_BRUT, SITUATION, NB_ENFANTS, REVENU_IMPOSABLE_ATTENDU"
     */
    @ParameterizedTest(name = "Test #{index}: {0}F, {1}, {2} enfants → {3}F/part")
    @CsvSource({
        "100000, CELIBATAIRE, 0, 54666.67",    // (100000 - 30000) / 1.5
        "100000, CELIBATAIRE, 3, 23333.33",    // (100000 - 30000) / 3.0
        "200000, MARIE, 0, 70000.00",          // (200000 - 60000) / 2.0
        "200000, MARIE, 3, 40000.00",          // (200000 - 60000) / 3.5
        "1000000, MARIE, 8, 140000.00",        // (1000000 - 300000) / 5.0 (plafond parts)
        "60000, CELIBATAIRE, 0, 28000.00",     // (60000 - 18000) / 1.5
        "3000000, MARIE, 5, 540000.00"         // (3000000 - 300000) / 5.0
    })
    void testCalculerRevenuImposable(double salaireBrut, SituationFamiliale situation, 
                                     int nombreEnfants, double revenuImposableAttendu) {
        // Arrange
        Employe employe = new Employe(salaireBrut, situation, nombreEnfants);

        // Act
        double revenuImposableCalcule = CalculateurImpot.calculerRevenuImposable(employe);

        // Assert
        assertEquals(revenuImposableAttendu, revenuImposableCalcule, 0.01,
            String.format("Erreur pour %s avec %d enfants et salaire %.2f", 
                         situation, nombreEnfants, salaireBrut));
    }

    // ===============================================
    // TESTS PARAMÉTRÉS POUR LE SALAIRE NET
    // ===============================================

    /**
     * Test du calcul du salaire net.
     * Format CSV: "SALAIRE_BRUT, SALAIRE_NET_ATTENDU"
     */
    @ParameterizedTest(name = "Test #{index}: Brut {0} → Net {1}")
    @CsvSource({
        "60000, 42000",          // 60000 - 18000
        "100000, 70000",         // 100000 - 30000
        "500000, 350000",        // 500000 - 150000
        "1000000, 700000",       // 1000000 - 300000
        "3000000, 2700000"       // 3000000 - 300000
    })
    void testCalculerSalaireNet(double salaireBrut, double salaireNetAttendu) {
        // Arrange
        Employe employe = new Employe(salaireBrut, SituationFamiliale.CELIBATAIRE, 0);

        // Act
        double salaireNetCalcule = CalculateurImpot.calculerSalaireNet(employe);

        // Assert
        assertEquals(salaireNetAttendu, salaireNetCalcule, 0.01,
            String.format("Erreur pour le salaire brut %.2f", salaireBrut));
    }

    // ===============================================
    // TESTS DE VALIDATION DES CONTRAINTES
    // ===============================================

    /**
     * Test de validation: salaire inférieur au minimum.
     */
    @Test
    void testSalaireInferieurMinimum() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Employe(50000, SituationFamiliale.CELIBATAIRE, 0);
        }, "Devrait lever une exception pour salaire < 60000");
    }

    /**
     * Test de validation: salaire supérieur au maximum.
     */
    @Test
    void testSalaireSuperieurMaximum() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Employe(3500000, SituationFamiliale.MARIE, 2);
        }, "Devrait lever une exception pour salaire > 3000000");
    }

    /**
     * Test de validation: nombre d'enfants négatif.
     */
    @Test
    void testNombreEnfantsNegatif() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Employe(100000, SituationFamiliale.MARIE, -1);
        }, "Devrait lever une exception pour nombre d'enfants négatif");
    }

    /**
     * Test de validation: situation familiale nulle.
     */
    @Test
    void testSituationFamilialeNulle() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Employe(100000, null, 2);
        }, "Devrait lever une exception pour situation familiale nulle");
    }

    // ===============================================
    // TESTS AUX VALEURS LIMITES
    // ===============================================

    /**
     * Test aux limites: salaire minimum acceptable.
     */
    @Test
    void testSalaireMinimumAcceptable() {
        assertDoesNotThrow(() -> {
            Employe employe = new Employe(60000, SituationFamiliale.CELIBATAIRE, 0);
            assertEquals(60000, employe.getSalaireBrut());
        }, "Le salaire minimum (60000) devrait être accepté");
    }

    /**
     * Test aux limites: salaire maximum acceptable.
     */
    @Test
    void testSalaireMaximumAcceptable() {
        assertDoesNotThrow(() -> {
            Employe employe = new Employe(3000000, SituationFamiliale.MARIE, 2);
            assertEquals(3000000, employe.getSalaireBrut());
        }, "Le salaire maximum (3000000) devrait être accepté");
    }

    /**
     * Test aux limites: plafond du nombre de parts.
     */
    @Test
    void testPlafondNombreParts() {
        Employe employe = new Employe(100000, SituationFamiliale.MARIE, 10);
        double parts = CalculateurImpot.calculerNombreParts(employe);
        
        assertEquals(5.0, parts, 0.01, 
            "Le nombre de parts ne devrait jamais dépasser 5");
    }

    /**
     * Test de génération du résumé fiscal.
     */
    @Test
    void testGenererResumeFiscal() {
        Employe employe = new Employe(200000, SituationFamiliale.MARIE, 2);
        String resume = CalculateurImpot.genererResumeFiscal(employe);
        
        assertNotNull(resume, "Le résumé ne devrait pas être null");
        assertTrue(resume.contains("RÉSUMÉ FISCAL"), "Le résumé devrait contenir le titre");
        assertTrue(resume.contains("200000"), "Le résumé devrait contenir le salaire");
    }
}
