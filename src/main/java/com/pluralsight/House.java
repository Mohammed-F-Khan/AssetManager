package com.pluralsight;

// House class - This is a sub or child class that inherits from Asset
// add new properties specific to houses
public class House extends Asset {
    // PROPERTIES specific to houses only
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;


    public House(String description, String dateAcquired, double originalCost,
                 String address, int condition, int squareFoot, int lotSize) {

        super(description, dateAcquired, originalCost);

        // House-specific properties
        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }


    public String getAddress() {
        return address;
    }

    public int getCondition() {
        return condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }


    public void setAddress(String address) {
        this.address = address;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }


    @Override
    public double getValue() {
        // Calculate house value based on condition
        double valuePerSquareFoot = 0;  // Start at 0


        if (condition == 1) {              // If its excellent
            valuePerSquareFoot = 180.00;
        } else if (condition == 2) {       // If its good
            valuePerSquareFoot = 130.00;
        } else if (condition == 3) {       // If its fair
            valuePerSquareFoot = 90.00;
        } else if (condition == 4) {       // If its poor
            valuePerSquareFoot = 80.00;
        }

        // Calculate the house value:
        // (square feet × price per square foot) + (lot size × $0.25)
        double houseValue = (squareFoot * valuePerSquareFoot) + (lotSize * 0.25);

        return houseValue;  // Returns the calculated value
    }
}