package com.suryashakti.ui.main;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.ui.auth.LoginActivity;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends AppCompatActivity {
    protected void onCreate(Bundle b){
        super.onCreate(b);setContentView(R.layout.activity_main);
        
        // Background Animation
        View root = findViewById(R.id.main);
        ValueAnimator anim = ValueAnimator.ofObject(new ArgbEvaluator(), 0xFF1A1A2E, 0xFF2D2D44, 0xFF1A1A2E);
        anim.setDuration(8000);
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.addUpdateListener(animation -> root.setBackgroundColor((int) animation.getAnimatedValue()));
        anim.start();

        StorageManager s=StorageManager.get(this);
        if(s.getUser()==null){startActivity(new Intent(this,LoginActivity.class));finish();return;}
        findViewById(R.id.btnLogout).setOnClickListener(v->{s.logout();startActivity(new Intent(this,LoginActivity.class));finish();});
        TabLayout tl=findViewById(R.id.tabLayout);ViewPager2 vp=findViewById(R.id.viewPager);
        vp.setAdapter(new SctionsPageAdapter(this));
        new TabLayoutMediator(tl,vp,(t,p)->{String[] tits={"📊","📈","🗺️","🏆","🔋","⚙️"};t.setText(tits[p]);}).attach();}}