package com.factory.model;

public class Project {
    private int id;
    private String name;
    private int totalBlocks;
    private int importedBlocks;

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTotalBlocks() {
        return totalBlocks;
    }

    public void setTotalBlocks(int totalBlocks) {
        this.totalBlocks = totalBlocks;
    }

    public int getImportedBlocks() {
        return importedBlocks;
    }

    public void setImportedBlocks(int importedBlocks) {
        this.importedBlocks = importedBlocks;
    }
}
