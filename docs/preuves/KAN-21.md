# KAN-21 : première analyse Semgrep

- Règles : p/java et p/owasp-top-ten (71 règles exécutées, 25 fichiers).
- Résultat : 0 finding, donc aucun faux positif à classer.
- Limite : un résultat vide ne prouve pas que l'application est sûre. L'API n'a pas d'authentification et /rest expose l'entité, ce que cette analyse n'a pas signalé.
- Suite (KAN-22) : règle personnalisée et injection SQL de test.
