package com.pluralsight;


import java.util.ArrayList;


public class Main {

    public static void main(String[] args) {

        ArrayList<Asset> myAssets = new ArrayList<Asset>();

        // CREATE AND ADD HOUSES to the ArrayList

        House myHouse = new House(
                "My House",           // description
                "2018-05-15",         // dateAcquired
                250000.00,            // originalCost
                "123 Main Street",    // address
                2,                    // condition (2 = good)
                2000,                 // squareFoot
                8000                  // lotSize
        );
        myAssets.add(myHouse);    // Add to the ArrayList

        // House 2: Vacation home
        House vacationHome = new House(
                "Vacation Home",      // description
                "2020-07-20",         // dateAcquired
                180000.00,            // originalCost
                "456 Beach Road",     // address
                1,                    // condition (1 = excellent)
                1500,                 // squareFoot
                10000                 // lotSize
        );
        myAssets.add(vacationHome);  // Add to the ArrayList

        // CREATE AND ADD VEHICLES to the ArrayList
        // Vehicle 1: My car
        Vehicle myCar = new Vehicle(
                "My Car",             // description
                "2022-03-10",         // dateAcquired
                28000.00,             // originalCost
                "Honda Accord",       // makeModel
                2022,                 // year
                25000                 // odometer
        );
        myAssets.add(myCar);     // Add to the ArrayList

        // Vehicle 2: Tom's truck
        Vehicle tomsTruck = new Vehicle(
                "Tom's Truck",        // description
                "2015-11-01",         // dateAcquired
                35000.00,             // originalCost
                "Ford F-150",         // makeModel
                2015,                 // year
                120000                // odometer
        );
        myAssets.add(tomsTruck);  // Add to the ArrayList


        for (int i = 0; i < myAssets.size(); i++) {
            // Get the asset at position i
            Asset asset = myAssets.get(i);

            // Print basic information that all assets have
            System.out.println("Asset: " + asset.getDescription());
            System.out.println("  Acquired: " + asset.getDateAcquired());
            System.out.println("  Original Cost: $" + asset.getOriginalCost());
            System.out.println("  Current Value: $" + asset.getValue());


            if (myAssets.get(i) instanceof House) {

                House house = (House) myAssets.get(i);
                System.out.println("  Address: " + house.getAddress());
            }
            // Check if this asset is a Vehicle
            else if (myAssets.get(i) instanceof Vehicle) {

                Vehicle vehicle = (Vehicle) myAssets.get(i);
                System.out.println("  Vehicle: " + vehicle.getYear() + " " + vehicle.getMakeModel());
            }


            System.out.println();
        }
    }
}