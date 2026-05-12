package com.suryashakti.model;
public class DailyLog {
    private String id,date,weather;
    private double generationKwh,consumptionKwh,exportToGridKwh,savings,batteryLevel,co2Saved;
    public DailyLog(){}
    public DailyLog(String id,String date,double g,double c,String w,double e,double s,double b,double co2){
        this.id=id;this.date=date;this.generationKwh=g;this.consumptionKwh=c;this.weather=w;this.exportToGridKwh=e;this.savings=s;this.batteryLevel=b;this.co2Saved=co2;}
    public String getId(){return id;}public String getDate(){return date;}
    public double getGenerationKwh(){return generationKwh;}public double getConsumptionKwh(){return consumptionKwh;}
    public String getWeather(){return weather;}public double getExportToGridKwh(){return exportToGridKwh;}
    public double getSavings(){return savings;}public double getBatteryLevel(){return batteryLevel;}public double getCo2Saved(){return co2Saved;}
}