package com.sat.tmf.tkt.tktbooking.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sat.tmf.tkt.tktbooking.entity.Movie;
import com.sat.tmf.tkt.tktbooking.repo.MovieRepository;
@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepo;

    public List<Movie> getAllMovies() {
        return movieRepo.findAll();
    }
}
