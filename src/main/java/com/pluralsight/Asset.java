package com.pluralsight;


public class Asset {

    private String description;
    private String dateAcquired;
    private double originalCost;


    public Asset(String description, String dateAcquired, double originalCost) {
        this.description = description;      // "this" means "this object's variable"
        this.dateAcquired = dateAcquired;
        this.originalCost = originalCost;
    }


    public String getDescription() {
        return description;    // Give back the description
    }

    public String getDateAcquired() {
        return dateAcquired;   // Give back the date acquired
    }

    public double getOriginalCost() {
        return originalCost;   // Give back the original cost
    }


    public void setDescription(String description) {
        this.description = description;    // Update the description
    }

    public void setDateAcquired(String dateAcquired) {
        this.dateAcquired = dateAcquired;  // Update the date acquired
    }

    public void setOriginalCost(double originalCost) {
        this.originalCost = originalCost;  // Update the original cost
    }

    // getValue() - this method returns the current value of the asset
    public double getValue() {
        return originalCost;   // Return the original cost
    }
}