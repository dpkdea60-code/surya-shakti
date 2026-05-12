package com.suryashakti.ui;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.model.DailyLog;
import com.suryashakti.util.Calculations;
import java.util.List;
public class AchivementFragment extends Fragment {
    private StorageManager s;private LinearLayout bl;private ProgressBar pb;private TextView pt;
    private final String[][] badges={{"🌱","Green Starter","Log first day"},{"☀️","Solar Pro","7 days"},{"🏭","Prosumer","Export to grid"},{"💰","Bill Buster","Save ₹500"},{"📅","Month Champion","30 days"},{"🌍","Earth Saver","100+ kWh"},{"🏆","Energy Independent","100% for a day"},{"⚡","Week Warrior","₹100/week"},{"🔋","Battery Master","80% for 3 days"},{"🌟","Super Saver","₹2000+"}};
    public View onCreateView(LayoutInflater i,ViewGroup c,Bundle b){
        View v=i.inflate(R.layout.fragment_achievements,c,false);
        s=StorageManager.get(getContext());bl=v.findViewById(R.id.badgeList);pb=v.findViewById(R.id.progressBar);pt=v.findViewById(R.id.progressText);
        List<DailyLog> logs=s.getData().getDailyLogs();double tsav=Calculations.tsav(logs);double texp=Calculations.texp(logs);double tgen=Calculations.tgen(logs);
        int un=0;bl.removeAllViews();
        for(String[] bd:badges){boolean u=false;
            switch(bd[1]){case"Green Starter":u=logs.size()>=1;break;case"Solar Pro":u=logs.size()>=7;break;case"Prosumer":u=logs.stream().anyMatch(l->l.getExportToGridKwh()>0);break;case"Bill Buster":u=tsav>=500;break;case"Month Champion":u=logs.size()>=30;break;case"Earth Saver":u=tgen>=100;break;case"Energy Independent":u=logs.stream().anyMatch(l->l.getGenerationKwh()>=l.getConsumptionKwh());break;case"Super Saver":u=tsav>=2000;break;case"Week Warrior":u=logs.size()>=7&&logs.subList(0,Math.min(7,logs.size())).stream().mapToDouble(DailyLog::getSavings).sum()>=100;break;case"Battery Master":u=logs.stream().filter(l->l.getBatteryLevel()>=8).count()>=3;break;}
            if(u)un++;
            View vi=getLayoutInflater().inflate(R.layout.item_badge,null);((TextView)vi.findViewById(R.id.badgeIcon)).setText(bd[0]);((TextView)vi.findViewById(R.id.badgeTitle)).setText(bd[1]);((TextView)vi.findViewById(R.id.badgeDesc)).setText(bd[2]);TextView st=vi.findViewById(R.id.badgeStatus);st.setText(u?"Unlocked":"Locked");st.setTextColor(getResources().getColor(u?android.R.color.holo_green_light:android.R.color.darker_gray));bl.addView(vi);}
        pt.setText(un+"/10 Unlocked");pb.setProgress(un*10);return v;}}