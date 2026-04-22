package com.example.starsgallery.beans;

/**
 * Entité représentant une personnalité publique.
 */
public class Celebrity {
    private int identifier;
    private String fullName;
    private String pictureUrl;
    private float score;
    private static int seq = 0;

    public Celebrity(String fullName, String pictureUrl, float score) {
        this.identifier = ++seq;
        this.fullName = fullName;
        this.pictureUrl = pictureUrl;
        this.score = score;
    }

    public int getIdentifier() { return identifier; }
    public String getFullName() { return fullName; }
    public String getPictureUrl() { return pictureUrl; }
    public float getScore() { return score; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPictureUrl(String pictureUrl) { this.pictureUrl = pictureUrl; }
    public void setScore(float score) { this.score = score; }
}
