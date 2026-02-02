package net.esmtaql;

public class CalculImpot {

    /**
     * Calcule le salaire net mensuel selon les règles fiscales.
     * @param salaireBrut Salaire brut (entre 60.000 et 3.000.000)
     * @param estMarie Statut marital (true = marié, false = célibataire)
     * @param nombreEnfants Nombre d'enfants à charge
     * @return Le salaire net arrondi
     */
    public double calculerSalaireNet(double salaireBrut, boolean estMarie, int nombreEnfants) {

        // Validation basique (Optionnelle mais recommandée)
        if (salaireBrut < 60000 || salaireBrut > 3000000) {
            throw new IllegalArgumentException("Le salaire doit être compris entre 60 000 et 3 000 000 FCFA");
        }

        // 1. Calcul de l'abattement (30% du brut, plafonné à 300.000)
        double abattementCalcule = salaireBrut * 0.30;
        double abattement = Math.min(abattementCalcule, 300000);

        // 2. Calcul du nombre de parts
        // Célibataire = 1.5, Marié = 2.0. Chaque enfant ajoute 0.5.
        double partBase = estMarie ? 2.0 : 1.5;
        double partEnfants = nombreEnfants * 0.5;
        double nombreParts = partBase + partEnfants;

        // Plafonnement du nombre de parts à 5
        if (nombreParts > 5) {
            nombreParts = 5;
        }

        // 3. Calcul de l'impôt : (Brut - Abattement) / Parts
        double impot = (salaireBrut - abattement) / nombreParts;

        // 4. Calcul du Net
        return salaireBrut - impot;
    }
}