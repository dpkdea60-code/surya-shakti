package com.suryashakti.ui;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;
import com.suryashakti.R;
import com.suryashakti.data.StorageManager;
import com.suryashakti.ui.auth.LoginActivity;
import com.suryashakti.util.Calculations;
import com.suryashakti.util.LocaleHelper;

public class SettingsFragment extends Fragment {
    private StorageManager s;
    private EditText ir, ii;
    private TextView tu, te, tr;
    private RadioGroup rg;

    public View onCreateView(LayoutInflater i, ViewGroup c, Bundle b) {
        View v = i.inflate(R.layout.fragment_settings, c, false);
        s = StorageManager.get(getContext());
        tu = v.findViewById(R.id.txtUser); te = v.findViewById(R.id.txtEmail);
        ir = v.findViewById(R.id.inputRate); ii = v.findViewById(R.id.inputInvestment);
        tr = v.findViewById(R.id.txtPaybackResult); rg = v.findViewById(R.id.rgLanguage);

        var u = s.getUser(); if (u != null) { tu.setText(u.getName()); te.setText(u.getEmail()); }
        var d = s.getData(); ir.setText(String.valueOf(d.getPerUnitRate()));
        ii.setText(String.valueOf(d.getTotalInvestment()));

        // Language selection
        String curLang = d.getLanguage();
        if (curLang.equals("en")) rg.check(R.id.rbEn);
        else if (curLang.equals("kn")) rg.check(R.id.rbKn);
        else if (curLang.equals("hi")) rg.check(R.id.rbHi);

        rg.setOnCheckedChangeListener((group, id) -> {
            String lang = "en";
            if (id == R.id.rbKn) lang = "kn";
            else if (id == R.id.rbHi) lang = "hi";
            if (!lang.equals(d.getLanguage())) {
                d.setLanguage(lang); s.setUser(u); // Hack to save data via setUser if no direct save available
                // In a real app, I'd have a better save mechanism. StorageManager already has save(d) but it's private.
                // I'll update StorageManager later.
                Toast.makeText(getContext(), "Language changed. Restarting...", Toast.LENGTH_SHORT).show();
                getActivity().recreate();
            }
        });

        v.findViewById(R.id.btnUpdateRate).setOnClickListener(vv -> {
            try { s.rate(Double.parseDouble(ir.getText().toString())); Toast.makeText(getContext(), "Rate Updated!", Toast.LENGTH_SHORT).show(); }
            catch (Exception e) { Toast.makeText(getContext(), "Invalid", Toast.LENGTH_SHORT).show(); }
        });

        v.findViewById(R.id.btnCalcPayback).setOnClickListener(vv -> {
            try {
                double inv = Double.parseDouble(ii.getText().toString());
                d.setTotalInvestment(inv);
                double avgSav = Calculations.tsav(d.getDailyLogs()) / Math.max(1, d.getDailyLogs().size()) * 30;
                if (avgSav > 0) {
                    double years = inv / (avgSav * 12);
                    tr.setText(String.format("Estimated Payback: %.1f years", years));
                } else { tr.setText("Log more data to estimate ROI"); }
            } catch (Exception e) { Toast.makeText(getContext(), "Invalid investment", Toast.LENGTH_SHORT).show(); }
        });

        v.findViewById(R.id.btnBackup).setOnClickListener(vv -> {
            String j = s.exp();
            android.content.ClipboardManager cb = (android.content.ClipboardManager) getContext().getSystemService(getContext().CLIPBOARD_SERVICE);
            cb.setPrimaryClip(android.content.ClipData.newPlainText("solar_backup", j));
            Toast.makeText(getContext(), "Data copied to clipboard!", Toast.LENGTH_LONG).show();
        });

        v.findViewById(R.id.btnRestore).setOnClickListener(vv -> {
            EditText input = new EditText(getContext());
            new AlertDialog.Builder(getContext()).setTitle("Restore Data").setMessage("Paste JSON backup here:").setView(input)
                .setPositiveButton("Restore", (di, w) -> {
                    try { s.imp(input.getText().toString()); Toast.makeText(getContext(), "Restored!", Toast.LENGTH_SHORT).show(); getActivity().recreate(); }
                    catch (Exception e) { Toast.makeText(getContext(), "Invalid backup format", Toast.LENGTH_SHORT).show(); }
                }).setNegativeButton("Cancel", null).show();
        });

        v.findViewById(R.id.btnClear).setOnClickListener(vv -> {
            new AlertDialog.Builder(getContext()).setTitle("Clear Data").setMessage("This cannot be undone!").setPositiveButton("Yes", (di, ww) -> {
                s.clear(); Toast.makeText(getContext(), "Cleared", Toast.LENGTH_SHORT).show(); getActivity().recreate();
            }).setNegativeButton("No", null).show();
        });

        v.findViewById(R.id.btnLogoutSettings).setOnClickListener(vv -> {
            s.logout(); startActivity(new Intent(getContext(), LoginActivity.class)); getActivity().finish();
        });

        return v;
    }
}
