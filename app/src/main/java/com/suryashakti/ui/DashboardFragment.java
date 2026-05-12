package com.suryashakti.ui;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.model.DailyLog;
import com.suryashakti.util.Calculations;
import com.suryashakti.util.WeatherService;
import com.suryashakti.util.WeatherUtil;
import org.json.JSONObject;
import java.time.LocalDate;
import java.util.Calendar;
import java.util.List;

public class DashboardFragment extends Fragment {
    private StorageManager s;
    private TextView gen, cons, sav, ratio, wDesc, wTemp, wIcon, txtPred;
    private EditText ig, ic;
    private Button bl, bs, bdp;
    private ProgressBar bb;
    private String selDate = LocalDate.now().toString();

    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
        View v = i.inflate(R.layout.fragment_dashboard, c, false);
        s = StorageManager.get(getContext());
        gen = v.findViewById(R.id.txtGen); cons = v.findViewById(R.id.txtCons); sav = v.findViewById(R.id.txtSavings);
        ratio = v.findViewById(R.id.txtRatio);
        wDesc = v.findViewById(R.id.txtWeatherDesc); wTemp = v.findViewById(R.id.txtTemp);
        wIcon = v.findViewById(R.id.txtWeatherIcon); txtPred = v.findViewById(R.id.txtPrediction);
        ig = v.findViewById(R.id.inputGen); ic = v.findViewById(R.id.inputCons);
        bl = v.findViewById(R.id.btnLog); bs = v.findViewById(R.id.btnSimulate); bdp = v.findViewById(R.id.btnPickDate);
        bb = v.findViewById(R.id.batteryBar);

        load();
        fetchWeather();

        bdp.setOnClickListener(vv -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(getContext(), (view, year, month, dayOfMonth) -> {
                selDate = LocalDate.of(year, month + 1, dayOfMonth).toString();
                bdp.setText(selDate);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        bl.setOnClickListener(vv -> {
            try {
                double g = Double.parseDouble(ig.getText().toString());
                double cc = Double.parseDouble(ic.getText().toString());
                if (g < 0 || cc < 0) return;
                s.add(g, cc, selDate, null);
                load();
                ig.setText(""); ic.setText(""); selDate = LocalDate.now().toString(); bdp.setText("Pick Date (Optional)");
                Toast.makeText(getContext(), "Logged for " + selDate, Toast.LENGTH_SHORT).show();
            } catch (Exception e) {
                Toast.makeText(getContext(), "Enter valid numbers", Toast.LENGTH_SHORT).show();
            }
        });

        bs.setOnClickListener(vv -> { s.sim(null); load(); Toast.makeText(getContext(), "Simulated!", Toast.LENGTH_SHORT).show(); });
        return v;
    }

    private void fetchWeather() {
        WeatherService.fetch(new WeatherService.WeatherCallback() {
            @Override
            public void onSuccess(JSONObject data) {
                try {
                    JSONObject cur = data.getJSONObject("current_weather");
                    double temp = cur.getDouble("temperature");
                    int code = cur.getInt("weathercode");
                    String desc = WeatherService.getDesc(code);
                    wDesc.setText(desc);
                    wTemp.setText(temp + "°C");
                    wIcon.setText(desc.equals("Sunny") ? "☀️" : desc.equals("Cloudy") ? "☁️" : "🌧️");
                    
                    double cap = s.getData().getPanelCapacity();
                    double pred = cap * 5 * WeatherUtil.mult(desc);
                    txtPred.setText(String.format("Expected today: %.1f kWh based on %s sky.", pred, desc));
                } catch (Exception e) { onError(e.getMessage()); }
            }
            @Override public void onError(String error) { wDesc.setText("Weather unavailable"); }
        });
    }

    private void load() {
        var d = s.getData(); var logs = d.getDailyLogs(); String today = LocalDate.now().toString();
        DailyLog tl = logs.stream().filter(l -> l.getDate().equals(today)).findFirst().orElse(null);
        if (tl != null) {
            gen.setText(String.format("%.1f kWh", tl.getGenerationKwh()));
            cons.setText(String.format("%.1f kWh", tl.getConsumptionKwh()));
            sav.setText("₹" + String.format("%.0f", tl.getSavings()));
        } else { gen.setText("--"); cons.setText("--"); sav.setText("--"); }
        double tg = Calculations.tgen(logs); double tc = Calculations.tcons(logs);
        ratio.setText(logs.isEmpty() ? "0%" : (int) Math.min(100, Math.round((tg / Math.max(tc, 1)) * 100)) + "%");
        bb.setProgress((int) (d.getCurrentBatteryLevel() / d.getBatteryCapacity() * 100));
    }
}
