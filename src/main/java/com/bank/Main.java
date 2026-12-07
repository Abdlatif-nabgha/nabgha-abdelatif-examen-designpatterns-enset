package com.bank;

import com.bank.decorators.ElementTroncon;
import com.bank.decorators.ManutentionSpecialeDecorator;
import com.bank.decorators.SuiviRenforceDecorator;
import com.bank.decorators.Troncon;
import com.bank.model.Colis;
import com.bank.model.Site;
import com.bank.model.TypeSite;
import com.bank.observers.Expedition;
import com.bank.observers.ExpeditionObserver;
import com.bank.tarification.AncienCalculateur;
import com.bank.tarification.AncienCalculateurAdapter;
import com.bank.tarification.PolitiqueTarifaire;
import com.bank.tarification.TarifExpress;
import com.bank.tarification.TarifStandard;

import java.util.ArrayList;
import java.util.List;

public class Main {

    private static int testsReussis = 0;
    private static int testsEchoues = 0;

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("   TESTS DES DESIGN PATTERNS (INDIVIDUELS + ENSEMBLE)");
        System.out.println("============================================================\n");

        testStrategyPattern();
        testAdapterPattern();
        testDecoratorPattern();
        testStatePattern();
        testObserverPattern();
        testTousLesPatternsEnsemble();

        System.out.println("============================================================");
        System.out.printf("   RÉSUMÉ : %d réussis, %d échoués%n", testsReussis, testsEchoues);
        System.out.println("============================================================");

        if (testsEchoues > 0) {
            throw new AssertionError("Certains tests ont échoué (" + testsEchoues + ").");
        }
    }

    // -------------------------------------------------------------------------
    // 1. STRATEGY PATTERN (PolitiqueTarifaire : TarifStandard / TarifExpress)
    // -------------------------------------------------------------------------
    private static void testStrategyPattern() {
        System.out.println("--- 1. TEST DU PATTERN STRATEGY (PolitiqueTarifaire) ---");

        Site depot = new Site("DEP-1", "Dépôt Casablanca", TypeSite.DEPOT);
        Site tri = new Site("TRI-1", "Centre de tri Rabat", TypeSite.CENTRE_TRI);
        double poids = 2.0;      // kg
        double distance = 100.0; // km

        PolitiqueTarifaire standard = new TarifStandard();
        PolitiqueTarifaire express = new TarifExpress();

        // Standard : 5 + 0.08 * 100 + 1.50 * 2 = 16.00
        Troncon troncon = new Troncon(depot, tri, distance, standard);
        double coutStandard = troncon.calculerCout(poids);
        System.out.printf("  Tarif Standard (%.1f kg, %.1f km) = %.2f €%n", poids, distance, coutStandard);
        verifierProche("Coût avec TarifStandard", 16.00, coutStandard);

        // Changement dynamique de stratégie vers Express : 10 + 0.12 * 100 + 2 * 2 = 26.00
        troncon.setPolitique(express);
        double coutExpress = troncon.calculerCout(poids);
        System.out.printf("  Tarif Express  (%.1f kg, %.1f km) = %.2f €%n", poids, distance, coutExpress);
        verifierProche("Coût après changement vers TarifExpress", 26.00, coutExpress);

        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 2. ADAPTER PATTERN (AncienCalculateur -> PolitiqueTarifaire)
    // -------------------------------------------------------------------------
    private static void testAdapterPattern() {
        System.out.println("--- 2. TEST DU PATTERN ADAPTER (AncienCalculateurAdapter) ---");

        AncienCalculateur ancien = new AncienCalculateur();
        PolitiqueTarifaire adapter = new AncienCalculateurAdapter(ancien);

        double poidsKg = 2.0;    // 2000 g
        double distance = 100.0; // km

        // Ancien calculateur : 400 + 7 * 100 + 0.14 * 2000 = 1380 centimes = 13.80 €
        long centimesBruts = ancien.prixCentimes(2000, distance);
        double prixAdapte = adapter.calculerPrix(poidsKg, distance);

        System.out.printf("  AncienCalculateur brut  = %d centimes%n", centimesBruts);
        System.out.printf("  AncienCalculateurAdapter = %.2f €%n", prixAdapte);
        verifierProche("Conversion centimes -> euros", centimesBruts / 100.0, prixAdapte);
        verifierProche("Valeur attendue (13.80 €)", 13.80, prixAdapte);

        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 3. DECORATOR PATTERN (ElementTroncon + ManutentionSpeciale + SuiviRenforce)
    // -------------------------------------------------------------------------
    private static void testDecoratorPattern() {
        System.out.println("--- 3. TEST DU PATTERN DECORATOR (Options de Tronçon) ---");

        Site depot = new Site("DEP-1", "Dépôt Casablanca", TypeSite.DEPOT);
        Site relais = new Site("REL-1", "Point Relais Marrakech", TypeSite.POINT_RELAIS);
        double poids = 2.0;
        double distance = 100.0;

        ElementTroncon base = new Troncon(depot, relais, distance, new TarifStandard());
        ElementTroncon avecManutention = new ManutentionSpecialeDecorator(base);
        ElementTroncon avecSuivi = new SuiviRenforceDecorator(base);
        ElementTroncon cumule = new SuiviRenforceDecorator(new ManutentionSpecialeDecorator(base));

        System.out.printf("  Base (TarifStandard)                 = %.2f €%n", base.calculerCout(poids));
        System.out.printf("  + Manutention spéciale (+7 €)        = %.2f €%n", avecManutention.calculerCout(poids));
        System.out.printf("  + Suivi renforcé (+3 €)              = %.2f €%n", avecSuivi.calculerCout(poids));
        System.out.printf("  + Manutention + Suivi (+10 € cumulé) = %.2f €%n", cumule.calculerCout(poids));

        verifierProche("Coût de base", 16.00, base.calculerCout(poids));
        verifierProche("Coût avec ManutentionSpeciale", 23.00, avecManutention.calculerCout(poids));
        verifierProche("Coût avec SuiviRenforce", 19.00, avecSuivi.calculerCout(poids));
        verifierProche("Coût avec décorateurs empilés", 26.00, cumule.calculerCout(poids));

        // Vérifier que les métadonnées sont bien déléguées à travers les décorateurs
        verifierVrai("Délégation getDepart()", depot.equals(cumule.getDepart()));
        verifierVrai("Délégation getArrivee()", relais.equals(cumule.getArrivee()));
        verifierProche("Délégation getDistanceKm()", distance, cumule.getDistanceKm());

        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 4. STATE PATTERN (EtatPreparation -> EtatEnTransit -> EtatLivree)
    // -------------------------------------------------------------------------
    private static void testStatePattern() {
        System.out.println("--- 4. TEST DU PATTERN STATE (Cycle de vie Expédition) ---");

        Site depot = new Site("DEP-1", "Dépôt Casablanca", TypeSite.DEPOT);
        Site tri = new Site("TRI-1", "Centre de tri Rabat", TypeSite.CENTRE_TRI);
        Site relais = new Site("REL-1", "Point Relais Tanger", TypeSite.POINT_RELAIS);

        Colis colis = new Colis("COL-STATE-01", 3.0);
        Expedition expedition = new Expedition(colis);

        verifierEgal("État initial", "En préparation", expedition.getNomEtat());

        // Transitions interdites en préparation
        verifierException("Expédier sans itinéraire doit échouer",
                IllegalStateException.class, expedition::expedier);
        verifierException("Livrer en préparation doit échouer",
                IllegalStateException.class, expedition::confirmerLivraison);

        // Ajout d'un tronçon valide
        ElementTroncon t1 = new Troncon(depot, tri, 90.0, new TarifStandard());
        expedition.ajouterTroncon(t1);

        // Rupture de continuité (depart != tri)
        ElementTroncon tInvalide = new Troncon(depot, relais, 300.0, new TarifStandard());
        verifierException("Ajout d'un tronçon non continu doit échouer",
                IllegalArgumentException.class, () -> expedition.ajouterTroncon(tInvalide));

        // Ajout du 2e tronçon continu
        ElementTroncon t2 = new Troncon(tri, relais, 250.0, new TarifStandard());
        expedition.ajouterTroncon(t2);

        // Passage en transit
        expedition.expedier();
        System.out.println("  Transition -> " + expedition.getNomEtat());
        verifierEgal("État après expédition", "En transit", expedition.getNomEtat());

        // Opérations interdites en transit
        verifierException("Ajouter un tronçon en transit doit échouer",
                IllegalStateException.class, () -> expedition.ajouterTroncon(t2));
        verifierException("Expédier à nouveau en transit doit échouer",
                IllegalStateException.class, expedition::expedier);

        // Passage à livrée
        expedition.confirmerLivraison();
        System.out.println("  Transition -> " + expedition.getNomEtat());
        verifierEgal("État après livraison", "Livrée", expedition.getNomEtat());

        // Opérations interdites une fois livrée
        verifierException("Ajouter un tronçon une fois livrée doit échouer",
                IllegalStateException.class, () -> expedition.ajouterTroncon(t2));
        verifierException("Expédier une fois livrée doit échouer",
                IllegalStateException.class, expedition::expedier);
        verifierException("Confirmer livraison deux fois doit échouer",
                IllegalStateException.class, expedition::confirmerLivraison);

        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 5. OBSERVER PATTERN (ExpeditionObserver)
    // -------------------------------------------------------------------------
    private static void testObserverPattern() {
        System.out.println("--- 5. TEST DU PATTERN OBSERVER (Notifications) ---");

        Site depot = new Site("DEP-1", "Dépôt Casablanca", TypeSite.DEPOT);
        Site relais = new Site("REL-1", "Point Relais Fès", TypeSite.POINT_RELAIS);

        Expedition expedition = new Expedition(new Colis("COL-OBS-01", 1.5));
        expedition.ajouterTroncon(new Troncon(depot, relais, 290.0, new TarifStandard()));

        List<String> notificationsClient = new ArrayList<>();
        List<String> journalAudit = new ArrayList<>();

        ExpeditionObserver observateurClient = (exp, ancien, nouveau) -> {
            String msg = "[Client] " + ancien + " -> " + nouveau;
            notificationsClient.add(msg);
            System.out.println("  " + msg);
        };

        ExpeditionObserver observateurAudit = (exp, ancien, nouveau) -> {
            String msg = "[Audit]  " + ancien + " -> " + nouveau;
            journalAudit.add(msg);
            System.out.println("  " + msg);
        };

        expedition.addObserver(observateurClient);
        expedition.addObserver(observateurAudit);

        // 1re transition : les deux observateurs doivent être notifiés
        expedition.expedier();
        verifierEgal("Nombre de notifications client après expédition", "1", String.valueOf(notificationsClient.size()));
        verifierEgal("Nombre de logs audit après expédition", "1", String.valueOf(journalAudit.size()));

        // Désabonnement de l'observateur client
        expedition.removeObserver(observateurClient);

        // 2e transition : seul l'observateur audit doit être notifié
        expedition.confirmerLivraison();
        verifierEgal("Client ne reçoit plus de notification après removeObserver", "1", String.valueOf(notificationsClient.size()));
        verifierEgal("Audit reçoit la 2e notification", "2", String.valueOf(journalAudit.size()));
        verifierEgal("Dernier log audit", "[Audit]  En transit -> Livrée", journalAudit.get(1));

        System.out.println();
    }

    // -------------------------------------------------------------------------
    // 6. TEST D'INTÉGRATION : TOUS LES DESIGN PATTERNS ENSEMBLE
    // -------------------------------------------------------------------------
    private static void testTousLesPatternsEnsemble() {
        System.out.println("--- 6. TEST ENSEMBLE (Strategy + Adapter + Decorator + State + Observer) ---");

        // Sites du réseau logistique
        Site depot = new Site("DEP-CASA", "Dépôt Casablanca", TypeSite.DEPOT);
        Site centreTri = new Site("TRI-RBT", "Centre de tri Rabat", TypeSite.CENTRE_TRI);
        Site pointRelais = new Site("REL-TNG", "Point Relais Tanger", TypeSite.POINT_RELAIS);

        // Colis de 4.0 kg
        Colis colis = new Colis("COL-FULL-2026", 4.0);

        // Tronçon 1 : Strategy (TarifStandard puis basculé vers TarifExpress) + Decorator (ManutentionSpeciale)
        // TarifExpress(4 kg, 90 km) = 10 + 0.12 * 90 + 2 * 4 = 10 + 10.8 + 8 = 28.80 €
        // + ManutentionSpeciale (+7.00 €) = 35.80 €
        Troncon troncon1Base = new Troncon(depot, centreTri, 90.0, new TarifStandard());
        troncon1Base.setPolitique(new TarifExpress());
        ElementTroncon troncon1 = new ManutentionSpecialeDecorator(troncon1Base);

        // Tronçon 2 : Adapter (AncienCalculateurAdapter) + Decorators empilés (ManutentionSpeciale + SuiviRenforce)
        // AncienCalculateur(4000 g, 250 km) = 400 + 7 * 250 + 0.14 * 4000 = 400 + 1750 + 560 = 2710 centimes = 27.10 €
        // + ManutentionSpeciale (+7.00 €) + SuiviRenforce (+3.00 €) = 37.10 €
        PolitiqueTarifaire politiqueLegacy = new AncienCalculateurAdapter(new AncienCalculateur());
        ElementTroncon troncon2Base = new Troncon(centreTri, pointRelais, 250.0, politiqueLegacy);
        ElementTroncon troncon2 = new SuiviRenforceDecorator(new ManutentionSpecialeDecorator(troncon2Base));

        // Expédition (State + Observer)
        Expedition expedition = new Expedition(colis);
        List<String> historique = new ArrayList<>();

        expedition.addObserver((exp, ancien, nouveau) -> {
            String entree = String.format("  [Notif %s] %s -> %s (coût total : %.2f €)",
                    colis.getReference(), ancien, nouveau, exp.estimerCout());
            historique.add(ancien + " -> " + nouveau);
            System.out.println(entree);
        });

        // Construction de l'itinéraire en état "En préparation"
        expedition.ajouterTroncon(troncon1);
        expedition.ajouterTroncon(troncon2);

        double coutTotal = expedition.estimerCout();
        double coutAttendu = 35.80 + 37.10; // 72.90 €
        System.out.printf("  Colis %s (%.1f kg)%n", colis.getReference(), colis.getPoidsKg());
        System.out.printf("  Tronçon 1 (%s -> %s) : %.2f €%n",
                troncon1.getDepart().getNom(), troncon1.getArrivee().getNom(), troncon1.calculerCout(colis.getPoidsKg()));
        System.out.printf("  Tronçon 2 (%s -> %s) : %.2f €%n",
                troncon2.getDepart().getNom(), troncon2.getArrivee().getNom(), troncon2.calculerCout(colis.getPoidsKg()));
        System.out.printf("  Coût total estimé : %.2f €%n", coutTotal);

        verifierVrai("Itinéraire valide", expedition.isItineraireValide());
        verifierProche("Coût total combiné (Strategy+Adapter+Decorator)", coutAttendu, coutTotal);

        // Exécution complète du cycle de vie (State + Observer)
        expedition.expedier();
        verifierEgal("État après expédition", "En transit", expedition.getNomEtat());

        // Tentative de modification en transit (bloquée par State)
        verifierException("Modification bloquée en transit",
                IllegalStateException.class, () -> expedition.ajouterTroncon(troncon2));

        expedition.confirmerLivraison();
        verifierEgal("État final", "Livrée", expedition.getNomEtat());

        // Vérification des notifications reçues par l'Observer
        verifierEgal("Nombre total de transitions notifiées", "2", String.valueOf(historique.size()));
        verifierEgal("Transition 1", "En préparation -> En transit", historique.get(0));
        verifierEgal("Transition 2", "En transit -> Livrée", historique.get(1));

        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Helpers de vérification
    // -------------------------------------------------------------------------
    private static void verifierProche(String label, double attendu, double obtenu) {
        if (Math.abs(attendu - obtenu) < 1e-6) {
            testsReussis++;
            System.out.printf("  [OK]   %s (%.2f)%n", label, obtenu);
        } else {
            testsEchoues++;
            System.out.printf("  [FAIL] %s : attendu=%.2f, obtenu=%.2f%n", label, attendu, obtenu);
        }
    }

    private static void verifierEgal(String label, String attendu, String obtenu) {
        if (attendu.equals(obtenu)) {
            testsReussis++;
            System.out.printf("  [OK]   %s (%s)%n", label, obtenu);
        } else {
            testsEchoues++;
            System.out.printf("  [FAIL] %s : attendu='%s', obtenu='%s'%n", label, attendu, obtenu);
        }
    }

    private static void verifierVrai(String label, boolean condition) {
        if (condition) {
            testsReussis++;
            System.out.printf("  [OK]   %s%n", label);
        } else {
            testsEchoues++;
            System.out.printf("  [FAIL] %s%n", label);
        }
    }

    private static void verifierException(String label, Class<? extends Throwable> typeAttendu, Runnable action) {
        try {
            action.run();
            testsEchoues++;
            System.out.printf("  [FAIL] %s : aucune exception levée (attendue: %s)%n",
                    label, typeAttendu.getSimpleName());
        } catch (Throwable t) {
            if (typeAttendu.isInstance(t)) {
                testsReussis++;
                System.out.printf("  [OK]   %s (%s: %s)%n", label, t.getClass().getSimpleName(), t.getMessage());
            } else {
                testsEchoues++;
                System.out.printf("  [FAIL] %s : attendue=%s, obtenue=%s%n",
                        label, typeAttendu.getSimpleName(), t.getClass().getSimpleName());
            }
        }
    }
}
