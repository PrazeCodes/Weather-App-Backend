package com.example.Weather_App.Service;


import com.example.Weather_App.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${Weather.api.Key}")  // to access properties of resources , we have to use values.
    private String apiKey;
    @Value("${Weather.api.forcast.url}")
    private String apiForecastUrl;
    @Value("${Weather.api.url}")
    private String apiUrl;




    private RestTemplate template = new RestTemplate();
    public String test()
    {
        return "good";
    }

    public WeatherResponse getData(String city)
    {
        String url = apiUrl+"?key="+apiKey+"&q="+city;
        Root forObject = template.getForObject(url, Root.class);
        WeatherResponse weatherResponse = new WeatherResponse();
        weatherResponse.setCity(forObject.getLocation().name);
        weatherResponse.setRegion(forObject.getLocation().region);
        weatherResponse.setCountry(forObject.getLocation().country);
        weatherResponse.setCondition((forObject.getCurrent().getCondition().text));
        weatherResponse.setTemperature(forObject.getCurrent().temp_c);
        return weatherResponse;
    }
    public MyForCast getForecast(String city, int days)
    {
   //http://api.weatherapi.com/v1/forecast.json?
        // key=67826ae82cec4982a15111636251908&q=London// &days=7

        MyForCast forCast = new MyForCast();

        WeatherResponse weatherResponse = getData(city);
        MyForCast response = new MyForCast();
        response.setWeatherResponse(weatherResponse);

        List<DayTemp> dayList = new ArrayList<>();
        String url = apiForecastUrl+"?key="+apiKey+"&q="+city+"&days="+days;
        Root apiResponse = template.getForObject(url, Root.class);
        Forecast forecast = apiResponse.getForecast();

        for(ForecastDay alForcast : forecast.getForecastday())
        {
            DayTemp d = new DayTemp();
            d.setDate(alForcast.getDate());
            d.setMinTemp(alForcast.getDay().getMintemp_c());
            d.setAvgTemp(alForcast.getDay().getAvgtemp_c());
            d.setMaxTemp(alForcast.getDay().getMaxtemp_c());
            dayList.add(d);
        }
        response.setDayTemp(dayList);
        return response;
    }


}

