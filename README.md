# Design Patterns — Gestion d'Expéditions de Colis

Application Java illustrant l'utilisation combinée de **5 design patterns** dans un système logistique de calcul de tarifs et de suivi d'expéditions.

## Design Patterns implémentés

| Pattern | Package | Classes principales | Rôle |
| :--- | :--- | :--- | :--- |
| **Strategy** | `com.bank.tarification` | `PolitiqueTarifaire`, `TarifStandard`, `TarifExpress` | Changer dynamiquement la politique de calcul de prix d'un tronçon. |
| **Adapter** | `com.bank.tarification` | `AncienCalculateur`, `AncienCalculateurAdapter` | Adapter un ancien calculateur (grammes / centimes) à l'interface `PolitiqueTarifaire` (kg / €). |
| **Decorator** | `com.bank.decorators` | `ElementTroncon`, `Troncon`, `OptionTronconDecorator`, `ManutentionSpecialeDecorator`, `SuiviRenforceDecorator` | Ajouter et cumuler des options tarifaires sur un tronçon (+7 € manutention spéciale, +3 € suivi renforcé). |
| **State** | `com.bank.observers` | `EtatExpedition`, `EtatPreparation`, `EtatEnTransit`, `EtatLivree`, `Expedition` | Gérer le cycle de vie d'une expédition et contrôler les transitions autorisées. |
| **Observer** | `com.bank.observers` | `ExpeditionObserver`, `Expedition` | Notifier automatiquement les abonnés lors de chaque changement d'état. |

## Structure du projet

```text
src/main/java/com/bank/
├── Main.java               # Tests unitaires par pattern + test d'intégration complet
├── model/                  # Entités métier (Colis, Site, TypeSite)
├── tarification/           # Strategy & Adapter
├── decorators/             # Decorator (Troncon et options)
└── observers/              # State & Observer (Expedition et états)
```

## Prérequis

- Java 26
- Maven 3.9+

## Compilation et exécution

```bash
mvn compile
java -cp target/classes com.bank.Main
```

L'exécution lance les tests individuels de chaque pattern puis un scénario complet les combinant tous ensemble.
