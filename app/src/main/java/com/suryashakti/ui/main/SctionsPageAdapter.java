package com.suryashakti.ui.main;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.suryashakti.ui.*;
import com.suryashakti.ui.main.MainActivity;
public class SctionsPageAdapter extends FragmentStateAdapter {
    public SctionsPageAdapter(@NonNull MainActivity a){super(a);}
    @NonNull public Fragment createFragment(int p){
        switch(p){case 0:return new DashboardFragment();case 1:return new ReportsFragment();case 2:return new MapFragment();case 3:return new AchivementFragment();case 4:return new BatteryFragment();case 5:return new SettingsFragment();default:return new DashboardFragment();}}
    public int getItemCount(){return 6;}}