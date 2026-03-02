package com.example.forum.model;

import java.time.LocalDateTime;

public class Module {
    private int id;
    private String name;
    private String description;
    private String icon;
    private String color;
    private Integer createdBy;
    private LocalDateTime createdAt;
    private int topicCount; // computed

    public Module() {}

    public Module(int id, String name, String description, String icon, String color,
                  Integer createdBy, LocalDateTime createdAt, int topicCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.icon = icon;
        this.color = color;
        this.createdBy = createdBy;
        this.createdAt = createdAt;
        this.topicCount = topicCount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Integer getCreatedBy() { return createdBy; }
    public void setCreatedBy(Integer createdBy) { this.createdBy = createdBy; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public int getTopicCount() { return topicCount; }
    public void setTopicCount(int topicCount) { this.topicCount = topicCount; }
}
