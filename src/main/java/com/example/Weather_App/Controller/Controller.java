package com.example.Weather_App.Controller;


import com.example.Weather_App.Service.WeatherService;
import com.example.Weather_App.dto.MyForCast;
import com.example.Weather_App.dto.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class Controller {

    @Autowired
    private  WeatherService service;

    @GetMapping("/my/{city}")
    public WeatherResponse getWeather(@PathVariable String city)
    {
        return service.getData(city);
    }    @GetMapping("/forcast")
    public MyForCast getWeatherForcast(@RequestParam String city , @RequestParam int days)
    {
        return service.getForecast(city,days);
    }
}
