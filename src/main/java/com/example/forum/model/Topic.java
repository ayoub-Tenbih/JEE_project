package com.example.forum.model;

import java.time.LocalDateTime;

public class Topic {
    private int id;
    private String title;
    private String content;
    private int moduleId;
    private String moduleName; // joined
    private int authorId;
    private String authorUsername; // joined
    private boolean solved;
    private int views;
    private int messageCount; // computed
    private LocalDateTime createdAt;

    public Topic() {}

    public Topic(int id, String title, String content, int moduleId, String moduleName,
                 int authorId, String authorUsername, boolean solved, int views,
                 int messageCount, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.moduleId = moduleId;
        this.moduleName = moduleName;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.solved = solved;
        this.views = views;
        this.messageCount = messageCount;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public int getModuleId() { return moduleId; }
    public void setModuleId(int moduleId) { this.moduleId = moduleId; }

    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    public String getAuthorUsername() { return authorUsername; }
    public void setAuthorUsername(String authorUsername) { this.authorUsername = authorUsername; }

    public boolean isSolved() { return solved; }
    public void setSolved(boolean solved) { this.solved = solved; }

    public int getViews() { return views; }
    public void setViews(int views) { this.views = views; }

    public int getMessageCount() { return messageCount; }
    public void setMessageCount(int messageCount) { this.messageCount = messageCount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
