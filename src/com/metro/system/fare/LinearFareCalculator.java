

package com.metro.system.fare;

import com.metro.model.Station;

/**
 * Fare calculation for linear metro line with fixed fare per adjacent station
 */
public class LinearFareCalculator implements FareCalculator {

    private static final double FARE_PER_ADJACENT_STATION = 5.0;

    @Override
    public double calculateFare(Station source, Station destination) {
        int distance = Math.abs(destination.getPosition() - source.getPosition());
        return distance * FARE_PER_ADJACENT_STATION;
    }
}

