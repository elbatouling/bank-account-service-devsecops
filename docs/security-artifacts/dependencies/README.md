# Analyse des dépendances – Grype

## Outil utilisé
- Outil : Grype
- Version : 0.124.0
- Source analysée : SBOM CycloneDX généré avec Syft
- Rapport détaillé : `grype-dependencies.json`

## Résultats

L'analyse a détecté 16 vulnérabilités dans les dépendances Tomcat embarquées :

| Sévérité | Nombre |
|---|---:|
| Critical | 10 |
| High | 6 |
| **Total** | **16** |

Les composants concernés sont :
- `tomcat-embed-core` : version 11.0.29
- `tomcat-embed-websocket` : version 11.0.29

## Versions correctives indiquées

Grype indique les versions correctives suivantes :
- Tomcat 9 : 9.0.125
- Tomcat 10.1 : 10.1.63
- Tomcat 11 : 11.0.30

Pour la version actuellement détectée (11.0.29), la version corrective à examiner est donc **11.0.30**.

Les 16 vulnérabilités disposent d'une correction indiquée par Grype (`fix.state: fixed`). Cela ne signifie pas que la mise à jour a déjà été appliquée au projet.

## Conclusion

Le rapport met en évidence 10 vulnérabilités critiques et 6 vulnérabilités élevées dans Tomcat 11.0.29. Une mise à jour vers une version corrective devra être étudiée dans le cadre d'une action de remédiation.
