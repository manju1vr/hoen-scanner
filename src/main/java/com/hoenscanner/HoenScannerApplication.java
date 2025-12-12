package com.hoenscanner;

import io.dropwizard.Application;
import io.dropwizard.setup.Environment;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.hoenscanner.core.SearchResult;
import com.hoenscanner.resources.SearchResource;

import java.util.ArrayList;
import java.util.List;

public class HoenScannerApplication extends Application<HoenScannerConfiguration> {

    public static void main(String[] args) throws Exception {
        new HoenScannerApplication().run(args);
    }

    @Override
    public void run(HoenScannerConfiguration configuration, Environment environment) throws Exception {

        ObjectMapper mapper = new ObjectMapper();

        List<SearchResult> searchResults = new ArrayList<>();

        List<SearchResult> rentalCars = mapper.readValue(
                getClass().getResourceAsStream("/rental_cars.json"),
                new TypeReference<List<SearchResult>>() {}
        );

        List<SearchResult> hotels = mapper.readValue(
                getClass().getResourceAsStream("/hotels.json"),
                new TypeReference<List<SearchResult>>() {}
        );

        searchResults.addAll(rentalCars);
        searchResults.addAll(hotels);

        environment.jersey().register(new SearchResource(searchResults));
    }
}
