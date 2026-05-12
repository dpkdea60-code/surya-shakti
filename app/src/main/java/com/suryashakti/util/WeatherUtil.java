package com.suryashakti.util;
import java.util.Random;
public class WeatherUtil {
    private static final String[] C={"Sunny","Partly Cloudy","Cloudy","Rainy","Stormy"};
    private static final double[] W={0.30,0.30,0.20,0.15,0.05};
    private static final double[] M={1.0,0.75,0.45,0.2,0.1};
    private static final Random R=new Random();
    public static String get(){double r=R.nextDouble();double cum=0;for(int i=0;i<C.length;i++){cum+=W[i];if(r<=cum)return C[i];}return"Sunny";}
    public static double mult(String w){for(int i=0;i<C.length;i++){if(C[i].equals(w))return M[i];}return 0.5;}
    public static String suggest(String w){switch(w){case"Sunny":return"High Sun: Run heavy appliances now!";case"Partly Cloudy":return"Good sun: Run essential appliances.";case"Cloudy":return"Limited sun: Conserve battery.";case"Rainy":return"Low generation: Use grid power.";case"Stormy":return"Storm alert! Disconnect electronics.";default:return"";}}
}