# Quarkus LangChain4j Qdrant Sample

This sample is based on the [quarkus-langchain4j chatbot sample](https://github.com/quarkiverse/quarkus-langchain4j/tree/main/samples/chatbot) and uses Qdrant as the embedding store for RAG.

At startup, the application ingests the following banking catalog documents into Qdrant:

- `catalog/elite-money-market-account.txt`
- `catalog/retirement-money-market.txt`
- `catalog/smart-checking-account.txt`
- `catalog/standard-saving-account.txt`

## Start Qdrant

```bash
podman run -d -p 6334:6334 -p 6333:6333 qdrant/qdrant:v1.17.0
```

## Create a collection

```bash
curl -X PUT http://localhost:6333/collections/my-collection \
    -H "Content-Type: application/json" \
    -d '{
        "vectors": {
            "size": 1536,
            "distance": "Cosine"
        }
    }'
```

## Run the application

### JVM mode

```bash
mvn quarkus:dev -Pmvnpm
```

### Native mode

```bash
mvn package -Pnative,mvnpm -DskipTests
./target/quarkus-langchain4j-sample-qdrant-1.0-SNAPSHOT-runner
```

## Try it

```bash
curl "http://localhost:8080/bot?message=What+banking+products+do+you+offer"
```
