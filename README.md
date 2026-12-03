# Hubrix
Programma di gestione sviluppato con varie tecnologie.

## Architettura

```text
hubrix/
├── docker-compose.yml       # Orchestrazione dei microservizi in locale
├── .env.example             # Template delle variabili d'ambiente
├── .gitignore
├── README.md
└── services/
    ├── hb-gate/             # API Gateway / punto d'ingresso delle richieste
    ├── hb-core/             # Microservizio centrale / logica principale
    └── hb-biblio/           # Microservizio catalogo / gestione bibliografica
