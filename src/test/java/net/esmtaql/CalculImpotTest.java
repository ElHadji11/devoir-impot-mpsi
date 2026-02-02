package net.esmtaql;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculImpotTest {
    private CalculImpot service;

    @BeforeEach
    void setUp() {
        // Arrange : Initialisation avant chaque test
        service = new CalculImpot();
    }

    @DisplayName("Vérification du calcul Salaire Net (Scénarios variés)")
    @ParameterizedTest(name = "Test {index} : Brut={0}, Marié={1}, Enfants={2} => Net attendu={3}")
    @CsvSource({
            // Format: salaireBrut, estMarie, nombreEnfants, salaireNetAttendu

            // Cas 1: Célibataire sans enfant (Parts=1.5, Abattement non plafonné)
            // Brut 60k -> Abattement 18k -> Base 42k -> Impôt 28k -> Net 32k
            "60000, false, 0, 32000",

            // Cas 2: Marié 2 enfants (Parts=3.0, Abattement non plafonné)
            // Brut 500k -> Abattement 150k -> Base 350k -> Impôt 116,666.67 -> Net
            // 383,333.33
            "500000, true, 2, 383333.33",

            // Cas 3: Plafond de Parts (Marié + 8 enfants = 6 parts -> ramené à 5)
            // Brut 500k -> Base 350k -> Divisé par 5 -> Impôt 70k -> Net 430k
            "500000, true, 8, 430000",

            // Cas 4: Plafond d'Abattement (Haut Salaire > 1M)
            // Brut 2M -> Abattement calculé 600k (Plafonné à 300k) -> Base 1.7M
            // Célibataire (1.5 parts) -> Impôt 1,133,333.33 -> Net 866,666.67
            "2000000, false, 0, 866666.67"
    })
    void testCalculSalaireNet(double salaireBrut, boolean estMarie, int nombreEnfants, double resultatAttendu) {
        // Act
        double resultatReel = service.calculerSalaireNet(salaireBrut, estMarie, nombreEnfants);

        // Assert (avec tolérance 0.01 pour les doubles)
        assertEquals(resultatAttendu, resultatReel, 0.01,
                () -> "Le salaire net pour " + salaireBrut + " est incorrect");
    }
}
