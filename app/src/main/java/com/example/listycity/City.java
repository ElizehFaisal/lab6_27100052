package com.example.listycity;

/**
 * This class is used to store info about a city
 * It has a city name and a province name
 */
public class City implements Comparable<City> {

    /** the name of the city */
    private String city;

    /** the province that the city is in */
    private String province;

    /**
     * Constructor to make a new City object
     * @param city the name of the city
     * @param province the province the city is in
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name
     * @return the city name as a String
     */
    String getCityName() {
        return this.city;
    }

    /**
     * Gets the province name
     * @return the province name as a String
     */
    String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city to another city alphabetically by city name.
     * Returns a negative number if this city comes first 0 if they are the same and positive if the other city comes first.
     * @param other the other City we are comparing to
     * @return an int showing the comparison result
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Checks if two City objects are the same if they have the same name and province
     * @param o the object to compare with
     * @return true if they are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City other = (City) o;
        return this.city.equals(other.city) && this.province.equals(other.province);
    }

    /**
     * Generates a hash code
     * @return the hash code as an int
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(city, province);
    }
}