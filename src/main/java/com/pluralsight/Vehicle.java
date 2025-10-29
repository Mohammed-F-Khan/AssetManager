package com.pluralsight;

// Vehicle class - This is another sub class that inherits from Asset

public class Vehicle extends Asset {
    // PROPERTIES specific to vehicles only
    private String makeModel;
    private int year;
    private int odometer;

    // CONSTRUCTOR
    public Vehicle(String description, String dateAcquired, double originalCost,
                   String makeModel, int year, int odometer) {

        super(description, dateAcquired, originalCost);


        this.makeModel = makeModel;
        this.year = year;
        this.odometer = odometer;
    }


    public String getMakeModel() {
        return makeModel;
    }

    public int getYear() {
        return year;
    }

    public int getOdometer() {
        return odometer;
    }

    // SETTERS
    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    // OVERRIDE getValue() - calculate vehicle value based on age and mileage
    @Override
    public double getValue() {
        // STEP 1: Figure out how old the vehicle is
        int currentYear = 2025;              // The current year
        int age = currentYear - year;         // Calculate the age

        // STEP 2: Start with the original cost
        double value = getOriginalCost();     // Get the original cost from parent class

        // STEP 3: Reduce value based on age
        if (age >= 0 && age <= 3) {           // If 0-3 years old
            // Reduce by 3% per year
            // For example: if 2 years old, reduce by 6% total (2 × 3%)
            value = value - (value * 0.03 * age);
        } else if (age >= 4 && age <= 6) {    // If 4-6 years old
            // Reduce by 6% per year
            value = value - (value * 0.06 * age);
        } else if (age >= 7 && age <= 10) {   // If 7-10 years old
            // Reduce by 8% per year
            value = value - (value * 0.08 * age);
        } else {                               // If over 10 years old
            // Value is only $1000
            value = 1000.00;
        }

        // STEP 4: Check if over 100,000 miles
        if (odometer > 100000) {
            // Check if it's a Honda or Toyota (these hold value better)
            // contains() checks if the makeModel string has "Honda" or "Toyota" in it
            boolean isHondaOrToyota = makeModel.contains("Honda") || makeModel.contains("Toyota");

            // If it's NOT a Honda or Toyota, reduce value by 25%
            if (!isHondaOrToyota) {
                value = value * 0.75;  // Multiply by 0.75 to get 75% (reducing by 25%)
            }
        }

        return value;  // Return the final calculated value
    }
}