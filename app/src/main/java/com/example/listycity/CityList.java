package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class keeps track of a list of City objects
 */
public class CityList {

    private List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list.
     * If the city is already in the list it throws an exception since duplicates arent allowed.
     * @param city the city we want to add
     * @throws IllegalArgumentException if the city is already in the list
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Checks if a city is already in the list
     * @param city the city we are looking for
     * @return true if it's in the list false if not
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Removes a city from the list. If the city isn't in the list
     * it throws an exception.
     * @param city the city we want to remove
     * @throws IllegalArgumentException if the city is not found in the list
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns how many cities are currently in the list
     * @return the number of cities as an int
     */
    public int countCities() {
        return cities.size();
    }

    /**
     * Returns all the cities in the list sorted alphabetically by city name.
     * @return a sorted List of City objects
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

}