package com.suryashakti.ui;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import android.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.suryashakti.R;
public class MapFragment extends Fragment {
    private EditText si;private LinearLayout il;
    private final String[][] inst={{"SunCulture Solar","Jaipur","Rajasthan","4.8","+919876543210"},{"Green Energy","Delhi","Delhi","4.6","+919876543211"},{"SolarMax","Mumbai","Maharashtra","4.9","+919876543212"},{"EcoPower","Bengaluru","Karnataka","4.7","+919876543213"},{"Rooftop Solar","Pune","Maharashtra","4.5","+919876543214"},{"Surya Raksha","Ahmedabad","Gujarat","4.8","+919876543215"},{"CleanTech","Chennai","Tamil Nadu","4.4","+919876543216"},{"GreenGrid","Kolkata","West Bengal","4.6","+919876543217"}};
    public View onCreateView(LayoutInflater i,ViewGroup c,Bundle b){
        View v=i.inflate(R.layout.fragment_map,c,false);
        si=v.findViewById(R.id.searchInput);il=v.findViewById(R.id.installerList);
        fill("");
        si.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int co,int a){}public void onTextChanged(CharSequence s,int st,int bf,int co){fill(s.toString());}public void afterTextChanged(android.text.Editable s){}});
        return v;}
    private void fill(String q){il.removeAllViews();for(String[] i:inst){if(i[0].toLowerCase().contains(q.toLowerCase())||i[1].toLowerCase().contains(q)){View v=getLayoutInflater().inflate(R.layout.item_installer,null);((TextView)v.findViewById(R.id.instName)).setText(i[0]);((TextView)v.findViewById(R.id.instCity)).setText(i[1]+", "+i[2]);((TextView)v.findViewById(R.id.instRating)).setText("⭐ "+i[3]);String n=i[0];String p=i[4];v.setOnClickListener(vv->{String[] ops={"WhatsApp","Google Maps","Call"};new AlertDialog.Builder(getContext()).setTitle(n).setItems(ops,(d,w)->{if(w==0)startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/"+p+"?text=Hi%20"+Uri.encode(n)+"%20interested%20in%20solar")));else if(w==1)startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://www.google.com/maps/search/"+Uri.encode(n))));else startActivity(new Intent(Intent.ACTION_DIAL,Uri.parse("tel:"+p)));}).show();});il.addView(v);}}}}