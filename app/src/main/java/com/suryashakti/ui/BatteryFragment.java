package com.suryashakti.ui;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.util.WeatherUtil;
public class BatteryFragment extends Fragment {
    private StorageManager s;private ProgressBar bb;private TextView tl,ts;
    public View onCreateView(LayoutInflater i,ViewGroup c,Bundle b){
        View v=i.inflate(R.layout.fragment_battery,c,false);
        s=StorageManager.get(getContext());bb=v.findViewById(R.id.batteryBar);tl=v.findViewById(R.id.txtLevel);ts=v.findViewById(R.id.txtSuggestion);
        var d=s.getData();double bl=d.getCurrentBatteryLevel();double bc=d.getBatteryCapacity();int pct=(int)(bl/bc*100);bb.setProgress(pct);
        tl.setText(String.format("%.1f/%.1f kWh (%d%%)",bl,bc,pct));
        String w=WeatherUtil.get();String sug;
        if(pct>=80&&(w.equals("Sunny")||w.equals("Partly Cloudy")))sug="Export excess to grid!";
        else if(pct<=30&&(w.equals("Cloudy")||w.equals("Rainy")))sug="Conserve power tonight!";
        else if(pct<=15)sug="Critical! Switch to grid.";
        else sug="Battery at "+pct+"% - Normal operation.";
        ts.setText(sug);return v;}}