package com.example.demo.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import com.example.demo.model.Movie;

@Service
public class MovieService {

    private final String API_KEY = "17b5f0ef"; // replace with your OMDb API key
    private final String BASE_URL = "http://www.omdbapi.com/";

    private final RestTemplate restTemplate;

    public MovieService() {
        this.restTemplate = new RestTemplate();
    }

    public Movie findMovieByTitle(String title) {
        // Build URL with query parameters
        String url = UriComponentsBuilder.fromUriString(BASE_URL)
                .queryParam("t", title)
                .queryParam("plot", "full") // get full plot
                .queryParam("apikey", API_KEY)
                .toUriString();

        // Call API and return as Movie object
        return restTemplate.getForObject(url, Movie.class);
    }
}
