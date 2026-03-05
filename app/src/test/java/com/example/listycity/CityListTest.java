package com.example.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class CityListTest {

    private City mockCity(){
        return new City("Edmonton","Alberta");
    }

    private CityList mockCityList(){

        CityList cityList = new CityList();

        cityList.add(mockCity());

        return cityList;
    }

    @Test
    void testAdd(){

        CityList cityList = mockCityList();

        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina","Saskatchewan");

        cityList.add(city);

        assertEquals(2, cityList.getCities().size());

        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException(){

        CityList cityList = mockCityList();

        City city = mockCity();

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testHasCity(){

        CityList cityList = mockCityList();

        City city = mockCity();

        assertTrue(cityList.hasCity(city));
    }

    @Test
    void testDelete(){

        CityList cityList = mockCityList();

        City city = mockCity();

        cityList.delete(city);

        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteException(){

        CityList cityList = mockCityList();

        City city = new City("Toronto","Ontario");

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    void testCountCities(){

        CityList cityList = mockCityList();

        assertEquals(1, cityList.countCities());

        cityList.add(new City("Toronto","Ontario"));

        assertEquals(2, cityList.countCities());
    }

    @Test
    void testGetCities(){

        CityList cityList = mockCityList();

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        City city = new City("Charlottetown","Prince Edward Island");

        cityList.add(city);

        assertEquals(0, city.compareTo(cityList.getCities().get(0)));

        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }
}