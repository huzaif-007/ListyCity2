package com.example.listycity;

/**
 * This class represents a City object.
 * A city has a name and a province.
 */
public class City implements Comparable<City> {

    /** Name of the city */
    private String city;

    /** Province where the city is located */
    private String province;

    /**
     * Constructor that creates a City
     * @param city name of the city
     * @param province province of the city
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Returns the province name
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compare cities alphabetically by city name
     * @param o the city being compared
     * @return comparison result
     */
    @Override
    public int compareTo(City o){
        return this.city.compareTo(o.getCityName());
    }

    /**
     * Check if two cities are equal
     */
    @Override
    public boolean equals(Object obj){

        if(this == obj) return true;

        if(obj == null || getClass() != obj.getClass())
            return false;

        City city = (City) obj;

        return this.city.equals(city.city) &&
                this.province.equals(city.province);
    }

    /**
     * Generate hashcode for city object
     */
    @Override
    public int hashCode(){
        return city.hashCode() + province.hashCode();
    }
}