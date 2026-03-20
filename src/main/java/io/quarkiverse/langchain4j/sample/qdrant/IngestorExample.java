package io.quarkiverse.langchain4j.sample.qdrant;

import static dev.langchain4j.data.document.splitter.DocumentSplitters.recursive;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.inject.Inject;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import io.quarkus.logging.Log;
import io.quarkus.runtime.StartupEvent;

@ApplicationScoped
public class IngestorExample {

    private static final String[] CATALOG_FILES = {
            "catalog/elite-money-market-account.txt",
            "catalog/retirement-money-market.txt",
            "catalog/smart-checking-account.txt",
            "catalog/standard-saving-account.txt"
    };

    @Inject
    EmbeddingStore store;

    @Inject
    EmbeddingModel embeddingModel;

    public void ingest(@Observes StartupEvent event) {
        Log.info("Ingesting documents from classpath");
        TextDocumentParser parser = new TextDocumentParser();
        List<Document> documents = new ArrayList<>();
        for (String file : CATALOG_FILES) {
            InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(file);
            if (is != null) {
                documents.add(parser.parse(is));
            } else {
                Log.warnf("Could not find %s on classpath", file);
            }
        }
        var ingestor = EmbeddingStoreIngestor.builder()
                .embeddingStore(store)
                .embeddingModel(embeddingModel)
                .documentSplitter(recursive(500, 0))
                .build();
        ingestor.ingest(documents);
        Log.infof("Ingested %d documents.", documents.size());
    }
}
