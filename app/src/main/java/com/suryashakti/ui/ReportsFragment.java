package com.suryashakti.ui;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.model.DailyLog;
import com.suryashakti.util.Calculations;
import java.util.List;

public class ReportsFragment extends Fragment {
    private StorageManager s;
    private TextView ts, tco2, tg;
    private LinearLayout dl;

    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
        View v = i.inflate(R.layout.fragment_reports, c, false);
        s = StorageManager.get(getContext());
        ts = v.findViewById(R.id.txtTotalSavings); tco2 = v.findViewById(R.id.txtTotalCO2);
        tg = v.findViewById(R.id.txtTotalGen); dl = v.findViewById(R.id.dayList);
        load();
        return v;
    }

    private void load() {
        List<DailyLog> logs = s.last30();
        ts.setText("₹" + String.format("%.0f", Calculations.tsav(logs)));
        tco2.setText(String.format("%.1f kg", Calculations.tco2(logs)));
        tg.setText(String.format("%.1f kWh", Calculations.tgen(logs)));
        
        dl.removeAllViews();
        for (DailyLog l : logs) {
            View v = getLayoutInflater().inflate(R.layout.item_day_log, null);
            ((TextView) v.findViewById(R.id.itemDate)).setText(l.getDate());
            ((TextView) v.findViewById(R.id.itemGen)).setText(String.format("%.1f", l.getGenerationKwh()));
            ((TextView) v.findViewById(R.id.itemCons)).setText(String.format("%.1f", l.getConsumptionKwh()));
            ((TextView) v.findViewById(R.id.itemSavings)).setText("₹" + String.format("%.0f", l.getSavings()));
            
            v.setOnClickListener(vv -> {
                String m = String.format("Date: %s\nGen: %.1f kWh\nCons: %.1f kWh\nSavings: ₹%.0f\nWeather: %s\nCO2: %.1f kg", 
                    l.getDate(), l.getGenerationKwh(), l.getConsumptionKwh(), l.getSavings(), l.getWeather(), l.getCo2Saved());
                new AlertDialog.Builder(getContext()).setTitle("Day Detail").setMessage(m).setPositiveButton("OK", null).show();
            });
            dl.addView(v);
        }
    }
}
