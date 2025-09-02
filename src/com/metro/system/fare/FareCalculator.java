

package com.metro.system.fare;

import com.metro.model.Station;

public interface FareCalculator {

    /**
     * Calculate fare between two stations
     *
     * @param source      starting station
     * @param destination ending station
     * @return fare amount as double
     */
    double calculateFare(Station source, Station destination);
}

