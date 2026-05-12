package com.suryashakti.util;
import com.suryashakti.model.DailyLog;
import java.util.List;
public class Calculations {
    public static class SavingsResult{public double netUsage,savings,exportToGrid,gridUsage,gridCost,billWithoutSolar,billWithSolar;
        public SavingsResult(double n,double s,double e,double g,double gc,double bwo,double bw){this.netUsage=n;this.savings=s;this.exportToGrid=e;this.gridUsage=g;this.gridCost=gc;this.billWithoutSolar=bwo;this.billWithSolar=bw;}}
    public static SavingsResult calc(double gen,double cons,double rate,double expRate){
        double bwo=cons*rate,grid=Math.max(0,cons-gen),gc=grid*rate;
        if(gen>=cons){double ex=gen-cons;double ei=ex*rate*expRate;return new SavingsResult(0,cons*rate+ei,ex,0,0,bwo,0-ei);}
        else{return new SavingsResult(grid,gen*rate,0,grid,gc,bwo,gc);}}
    public static double co2(double k){return Math.round(k*0.417*100)/100.0;}
    public static int score(List<DailyLog> l){if(l.isEmpty())return 0;double tg=l.stream().mapToDouble(DailyLog::getGenerationKwh).sum();double tc=l.stream().mapToDouble(DailyLog::getConsumptionKwh).sum();if(tc==0)return 100;return(int)Math.min(100,Math.round((tg/tc)*100));}
    public static double tsav(List<DailyLog> l){return l.stream().mapToDouble(DailyLog::getSavings).sum();}
    public static double tco2(List<DailyLog> l){return l.stream().mapToDouble(DailyLog::getCo2Saved).sum();}
    public static double texp(List<DailyLog> l){return l.stream().mapToDouble(DailyLog::getExportToGridKwh).sum();}
    public static double tgen(List<DailyLog> l){return l.stream().mapToDouble(DailyLog::getGenerationKwh).sum();}
    public static double tcons(List<DailyLog> l){return l.stream().mapToDouble(DailyLog::getConsumptionKwh).sum();}
}