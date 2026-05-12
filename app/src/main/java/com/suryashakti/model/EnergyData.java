package com.suryashakti.model;
import java.util.ArrayList;import java.util.List;
public class EnergyData {
    private List<DailyLog> dailyLogs=new ArrayList<>();
    private double perUnitRate=8.0,batteryCapacity=10.0,currentBatteryLevel=0.0,panelCapacity=5.0,totalInvestment=0.0;
    private String language="en";
    public List<DailyLog> getDailyLogs(){return dailyLogs;}public double getPerUnitRate(){return perUnitRate;}
    public double getBatteryCapacity(){return batteryCapacity;}public double getCurrentBatteryLevel(){return currentBatteryLevel;}
    public double getPanelCapacity(){return panelCapacity;}
    public double getTotalInvestment(){return totalInvestment;}
    public void setTotalInvestment(double i){totalInvestment=i;}
    public String getLanguage(){return language;}
    public void setLanguage(String l){language=l;}
    public void setPerUnitRate(double r){perUnitRate=r;}
    public void setCurrentBatteryLevel(double l){currentBatteryLevel=l;}
}