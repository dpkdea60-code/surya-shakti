package com.suryashakti.data;
import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.suryashakti.model.*;
import com.suryashakti.util.Calculations;
import com.suryashakti.util.WeatherUtil;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
public class StorageManager {
    private static final String PREF="surya";private static final String KE="energy";private static final String KU="users";private static final String KUC="cur_user";
    private final SharedPreferences p;private final Gson g;private static StorageManager i;
    private StorageManager(Context c){p=c.getSharedPreferences(PREF,Context.MODE_PRIVATE);g=new Gson();}
    public static synchronized StorageManager get(Context c){if(i==null)i=new StorageManager(c);return i;}
    public User getUser(){String j=p.getString(KUC,null);return j!=null?g.fromJson(j,User.class):null;}
    public void setUser(User u){if(u!=null)p.edit().putString(KUC,g.toJson(u)).apply();else p.edit().remove(KUC).apply();}
    public boolean login(String e,String pw){String j=p.getString(KU,"[]");Type t=new TypeToken<ArrayList<User>>(){}.getType();List<User> us=g.fromJson(j,t);for(User u:us){if(u.getEmail().equals(e)&&u.getPassword().equals(pw)){setUser(u);return true;}}us.add(new User(e.split("@")[0],e,pw,"","",""));p.edit().putString(KU,g.toJson(us)).apply();setUser(us.get(us.size()-1));return true;}
    public void logout(){p.edit().remove(KUC).apply();}
    public EnergyData getData(){String j=p.getString(KE,null);return j!=null?g.fromJson(j,EnergyData.class):new EnergyData();}
    public void save(EnergyData d){p.edit().putString(KE,g.toJson(d)).apply();}
    public DailyLog add(double gen,double cons,String ds,String ww){
        EnergyData d=getData();String date=(ds!=null&&!ds.isEmpty())?ds:LocalDate.now().toString();
        String w=(ww!=null&&!ww.isEmpty())?ww:WeatherUtil.get();
        var c=Calculations.calc(gen,cons,d.getPerUnitRate(),0.7);double co2=Calculations.co2(gen);
        double bl=d.getCurrentBatteryLevel();
        if(date.equals(LocalDate.now().toString())){double net=gen-cons;bl=Math.max(0,Math.min(d.getBatteryCapacity(),bl+(net>0?net*0.3:net*0.5)));}
        DailyLog log=new DailyLog(date+"-"+System.currentTimeMillis(),date,gen,cons,w,c.exportToGrid,c.savings,bl,co2);
        List<DailyLog> logs=d.getDailyLogs();
        Optional<DailyLog> ex=logs.stream().filter(l->l.getDate().equals(date)).findFirst();
        ex.ifPresent(logs::remove);logs.add(0,log);d.setCurrentBatteryLevel(bl);save(d);return log;}
    public DailyLog sim(String d){String w=WeatherUtil.get();var data=getData();double gen=Math.round(data.getPanelCapacity()*5*WeatherUtil.mult(w)*100)/100.0;double cons=Math.round((5+Math.random()*4)*100)/100.0;return add(gen,cons,d,w);}
    public void rate(double r){var d=getData();d.setPerUnitRate(r);save(d);}
    public void clear(){p.edit().remove(KE).apply();}
    public List<DailyLog> last30(){var d=getData();return d.getDailyLogs().stream().sorted(Comparator.comparing(DailyLog::getDate).reversed()).limit(30).collect(Collectors.toList());}
    public String exp(){return g.toJson(getData());}
    public void imp(String j){save(g.fromJson(j,EnergyData.class));}
}