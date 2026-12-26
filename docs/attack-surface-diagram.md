flowchart TB
subgraph EXT["Zone 1 - Environnement externe / non fiable"]
USER["Utilisateur / Client HTTP"]
ATT["Attaquant potentiel"]
end

    subgraph APP["Zone 2 - Application Spring Boot : bank-account-service"]
        API["/api<br/>REST API"]
        REST["/rest<br/>Spring Data REST"]
        GQL["/graphql<br/>GraphQL API"]
        GRAPHIQL["/graphiql<br/>Interface GraphiQL"]
        SWAGGER["/swagger-ui<br/>Swagger UI"]
        H2["/h2-console<br/>Console H2"]
        
        SERVICE["Couche Service<br/>Logique métier"]
        REPO["Couche Repository<br/>Spring Data JPA"]
    end

    subgraph DATA["Zone 3 - Stockage des données"]
        DB[("Base de données H2<br/>Comptes bancaires")]
    end

    USER --> API
    USER --> REST
    USER --> GQL
    USER --> GRAPHIQL
    USER --> SWAGGER
    USER --> H2

    ATT -. "Tentatives d'accès" .-> API
    ATT -. "Tentatives d'accès" .-> GQL
    ATT -. "Tentatives d'accès" .-> H2
    ATT -. "Tentatives d'accès" .-> SWAGGER

    API --> SERVICE
    REST --> REPO
    GQL --> SERVICE
    SERVICE --> REPO
    REPO --> DB
    H2 --> DB

    classDef external fill:#fce8e6,stroke:#c62828,color:#222
    classDef application fill:#e3f2fd,stroke:#1565c0,color:#222
    classDef database fill:#e8f5e9,stroke:#2e7d32,color:#222

    class USER,ATT external
    class API,REST,GQL,GRAPHIQL,SWAGGER,H2,SERVICE,REPO application
    class DB database
