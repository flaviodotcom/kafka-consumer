# Kafka Consumer

Microservico Java/Spring para consumir eventos do Kafka e processar dados no MongoDB.

## Executar localmente

1. Copie um arquivo de exemplo:
`copy .env.development.example .env.development`

2. Edite `.env.development` com seus valores reais.

3. Exporte as variaveis do `.env.development` no shell e execute:
`mvn clean package`

## Variaveis de ambiente

Use `.env.example` ou `.env.development.example` como base.

```
SPRING_DATA_MONGODB_URI=mongodb://<user>:<password>@<host>:27017/
SPRING_DATA_MONGODB_DATABASE=<database_name>

URL_AMQSTREAMS=<kafka-bootstrap-host>:9092
GROUP_ID_CONFIG=<consumer-group>
KAFKA_TOPICS=<topic-1>,<topic-2>

KAFKA_PROTOCOL=SASL_SSL
KAFKA_SASL_MECHANISM=SCRAM-SHA-256
KAFKA_USER=<kafka-username>
KAFKA_PASSWORD=<kafka-password>

FILENAME_JKS=<path-to-truststore-jks>
PASSWORD_JKS=<truststore-password>
```

## Seguranca para publicar no GitHub

- Nao commitar `.env` nem arquivos `.env.*` com credenciais reais.
- Manter apenas arquivos de exemplo versionados (`.env.example`, `.env.development.example`).
- Revisar `configuration/configmap/kafka-consumer-cm.yaml` e `configuration/secret/kafka-consumer-secret.yaml` antes de cada deploy.
- Nao versionar truststores/keystores (`*.jks`, `*.p12`, `*.pfx`) nem artefatos de build (`target/`).
