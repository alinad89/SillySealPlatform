package be.kdg.sillysealplatform.chatbot.domain;

import be.kdg.sillysealplatform.common.events.DomainEvent;
import be.kdg.sillysealplatform.common.events.chatbot.PlatformInfoUpdatedEvent;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
public class PlatformInfo {
    private List<String> content = new ArrayList<>();
    private int totalChunk;
    private boolean autoChunk;
    private List<DomainEvent> events = new ArrayList<>();

    private static PlatformInfo instance;

    private PlatformInfo(List<String> content, int totalChunk, boolean autoChunk) {
        this.content = content;
        this.totalChunk = totalChunk;
        this.autoChunk = autoChunk;
    }

    public static PlatformInfo init(List<String> content, int totalChunk, boolean autoChunk) {
        if (instance != null) {
            throw new IllegalStateException("PlatformInfo already initialized");
        }
        instance = new PlatformInfo(content,totalChunk,autoChunk);
        return instance;
    }

    public static boolean isInitialized() {
        return instance != null;
    }

    public static PlatformInfo init() {
        return init(List.of(),0,false);
    }

    public static PlatformInfo getInstance() {
        if (instance == null) {
            return PlatformInfo.init();
        }
        return instance;
    }

    public void replaceRagVaultContent(List<String> content) {
        if (content == null) {
            throw new IllegalArgumentException("RAG vault content cannot be null");
        }
        for (String item : content) {
            requireNonBlank(item, "RAG vault content item");
        }
        this.content = content.isEmpty() ? List.of() : List.copyOf(content);
    }

    public void turnOnAutoChunk() {
        this.autoChunk = true;
    }

    public void turnOffAutoChunk() {
        this.autoChunk = false;
    }

    public void updateTotalChunks(int totalChunk) {
        this.totalChunk = totalChunk;
    }


    private void requireNonBlank(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " cannot be null or blank");
        }
    }
}
