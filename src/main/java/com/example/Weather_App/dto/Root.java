package com.example.Weather_App.dto;

import lombok.Getter;

public class Root{
    @Getter
    public Location location;
    @Getter
    public Current current;
    public Forecast forecast;


    public void setCurrent(Current current) {
        this.current = current;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public Forecast getForecast() {
        return forecast;
    }

    public void setForecast(Forecast forecast) {
        this.forecast = forecast;
    }
}