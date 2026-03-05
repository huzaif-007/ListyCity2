package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * This class keeps track of a list of City objects.
 */
public class CityList {

    /** List that stores city objects */
    private List<City> cities = new ArrayList<>();

    /**
     * Add a city to the list if it does not already exist
     * @param city candidate city
     */
    public void add(City city){

        if(cities.contains(city)){
            throw new IllegalArgumentException();
        }

        cities.add(city);
    }

    /**
     * Return a sorted list of cities
     * @return sorted city list
     */
    public List<City> getCities(){

        List<City> list = cities;

        Collections.sort(list);

        return list;
    }

    /**
     * Check if a city exists in the list
     * @param city city to check
     * @return true if city exists
     */
    public boolean hasCity(City city){
        return cities.contains(city);
    }

    /**
     * Delete a city from the list
     * @param city city to remove
     * @throws IllegalArgumentException if city not found
     */
    public void delete(City city){

        if(!cities.contains(city)){
            throw new IllegalArgumentException();
        }

        cities.remove(city);
    }

    /**
     * Count number of cities in the list
     * @return total number of cities
     */
    public int countCities(){
        return cities.size();
    }
}