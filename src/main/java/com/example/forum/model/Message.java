package com.example.forum.model;

import java.time.LocalDateTime;

public class Message {
    private int id;
    private String content;
    private int topicId;
    private int authorId;
    private String authorUsername; // joined
    private String authorAvatar;   // joined (url or null)
    private boolean accepted;
    private LocalDateTime createdAt;

    public Message() {}

    public Message(int id, String content, int topicId, int authorId, String authorUsername,
                   String authorAvatar, boolean accepted, LocalDateTime createdAt) {
        this.id = id;
        this.content = content;
        this.topicId = topicId;
        this.authorId = authorId;
        this.authorUsername = authorUsername;
        this.authorAvatar = authorAvatar;
        this.accepted = accepted;
        this.createdAt = createdAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public int getTopicId() { return topicId; }
    public void setTopicId(int topicId) { this.topicId = topicId; }

    public int getAuthorId() { return authorId; }
    public void setAuthorId(int authorId) { this.authorId = authorId; }

    public String getAuthorUsername() { return authorUsername; }
    public void setAuthorUsername(String authorUsername) { this.authorUsername = authorUsername; }

    public String getAuthorAvatar() { return authorAvatar; }
    public void setAuthorAvatar(String authorAvatar) { this.authorAvatar = authorAvatar; }

    public boolean isAccepted() { return accepted; }
    public void setAccepted(boolean accepted) { this.accepted = accepted; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
