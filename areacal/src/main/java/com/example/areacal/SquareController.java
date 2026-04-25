package com.example.areacal;

import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class SquareController {

    @GetMapping("/area")
    public double getArea(@RequestParam double side) {
        return side * side;
    }
}