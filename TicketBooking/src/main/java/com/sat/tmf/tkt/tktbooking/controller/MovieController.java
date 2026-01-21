package com.sat.tmf.tkt.tktbooking.controller;

import com.sat.tmf.tkt.tktbooking.services.MovieService;
import com.sat.tmf.tkt.tktbooking.entity.Movie;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping("/userHome")
    public String loadUserHome(Model model) {

        List<Movie> movies = movieService.getAllMovies();
        model.addAttribute("movies", movies);

        return "user_home";
    }
}
