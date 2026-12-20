package com.harbhajanprajapati.school;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

public class MainActivity extends Activity {
    private final int green=Color.rgb(19,105,78), dark=Color.rgb(27,48,40), pale=Color.rgb(241,247,243);
    private LinearLayout root, body;
    private SharedPreferences prefs;
    private JSONArray notices;

    @Override public void onCreate(Bundle b){super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(13,74,54)); getWindow().setNavigationBarColor(Color.rgb(13,74,54));
        prefs=getSharedPreferences("school_app",MODE_PRIVATE); loadNotices(); home();
    }
    private void loadNotices(){try{notices=new JSONArray(prefs.getString("notices","[]"));}catch(Exception e){notices=new JSONArray();}}
    private void saveNotices(){prefs.edit().putString("notices",notices.toString()).apply();}
    private void shell(String heading){
        ScrollView sc=new ScrollView(this); sc.setFillViewport(true);
        root=new LinearLayout(this); root.setOrientation(1); root.setPadding(dp(17),dp(17),dp(17),dp(26)); root.setBackgroundColor(pale); sc.addView(root);
        TextView top=txt("HP",25,Color.WHITE,true); top.setGravity(Gravity.CENTER); top.setBackground(bg(green,18));
        LinearLayout.LayoutParams logo=new LinearLayout.LayoutParams(dp(58),dp(58)); logo.gravity=Gravity.CENTER_HORIZONTAL; root.addView(top,logo);
        TextView title=txt("Harbhajan Prajapati\nGirls Inter College",22,dark,true); title.setGravity(Gravity.CENTER); title.setPadding(0,dp(10),0,dp(3)); root.addView(title);
        TextView sub=txt("विद्यालय मोबाइल ऐप  •  सत्र 2026–27",13,green,true); sub.setGravity(Gravity.CENTER); root.addView(sub);
        TextView h=txt(heading,19,green,true); h.setPadding(0,dp(20),0,dp(12)); root.addView(h);
        body=new LinearLayout(this); body.setOrientation(1); root.addView(body);
        setContentView(sc);
        Button home=btn("⌂  मुख्य पृष्ठ"); home.setOnClickListener(v->home()); root.addView(home);
    }
    private void home(){
        shell("विद्यालय परिवार में आपका स्वागत है");
        add("🏫  विद्यालय परिचय","विद्यालय की जानकारी और उद्देश्य",()->about());
        add("📢  सूचना एवं घोषणाएँ","नवीनतम विद्यालय सूचनाएँ",()->showNotices());
        add("📚  कक्षा 9 एवं 10","कक्षा 9 और 10 की पढ़ाई व जानकारी",()->classes("कक्षा 9 एवं 10"));
        add("🎓  कक्षा 11 एवं 12","विषयवार अध्ययन और जानकारी",()->classes("कक्षा 11 एवं 12"));
        add("📝  परीक्षा एवं परिणाम","परीक्षा कार्यक्रम और परिणाम संबंधी जानकारी",()->exams());
        add("☎  संपर्क करें","विद्यालय से संपर्क की जानकारी",()->contact());
        add("🔐  Admin Panel","विद्यालय व्यवस्थापक के लिए",()->adminLogin());
        TextView note=txt("महत्वपूर्ण: ऑनलाइन अपडेट और सभी मोबाइलों पर एक साथ सूचना पहुँचाने के लिए सुरक्षित सर्वर/डेटाबेस जोड़ना अगला चरण होगा।",12,Color.DKGRAY,false); note.setPadding(dp(4),dp(18),dp(4),0); body.addView(note);
    }
    private void add(String title,String desc,Runnable action){
        LinearLayout c=new LinearLayout(this); c.setOrientation(1); c.setPadding(dp(15),dp(14),dp(15),dp(14)); c.setBackground(bg(Color.WHITE,14)); c.setElevation(dp(2));
        TextView t=txt(title+"  ›",17,green,true), d=txt(desc,13,Color.DKGRAY,false); d.setPadding(0,dp(5),0,0); c.addView(t); c.addView(d);
        LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2); p.bottomMargin=dp(11); body.addView(c,p); c.setOnClickListener(v->action.run());
    }
    private void about(){shell("विद्यालय परिचय"); paragraph("हरभजन प्रजापति कन्या इंटर कॉलेज, लगौन, जनपद ललितपुर, उत्तर प्रदेश।\\n\\nविद्यालय का उद्देश्य छात्राओं को गुणवत्तापूर्ण शिक्षा, अनुशासन और सर्वांगीण विकास के अवसर प्रदान करना है।\\n\\nयह परिचय विद्यालय द्वारा अंतिम सत्यापन के बाद प्रकाशित किया जाए।");}
    private void classes(String c){shell(c); paragraph("यहाँ कक्षा-वार विषय, पाठ्यक्रम, अध्ययन सामग्री और अभ्यास प्रश्न उपलब्ध कराए जाएँगे।\\n\\nकक्षा 9 • कक्षा 10 • कक्षा 11 • कक्षा 12\\n\\nअध्यायवार PDF/वीडियो और प्रश्न बैंक जोड़ने के लिए व्यवस्थापक पैनल के अगले ऑनलाइन संस्करण में सामग्री प्रबंधन जोड़ा जाएगा।");}
    private void exams(){shell("परीक्षा एवं परिणाम"); paragraph("इस सेक्शन में परीक्षा समय-सारणी, प्रवेश पत्र संबंधी सूचना, प्री-बोर्ड, प्रायोगिक परीक्षा और परिणाम प्रकाशित किए जाएँगे।\\n\\nअभी व्यक्तिगत अंक देखने की सुविधा सक्रिय नहीं है।");}
    private void contact(){shell("संपर्क करें"); paragraph("विद्यालय: Harbhajan Prajapati Girls Inter College\\nस्थान: लगौन, जनपद ललितपुर, उत्तर प्रदेश\\n\\nफोन नंबर और ईमेल विद्यालय द्वारा सत्यापन के बाद यहाँ जोड़े जाएँगे।");}
    private void showNotices(){shell("सूचना एवं घोषणाएँ"); loadNotices(); if(notices.length()==0){paragraph("अभी कोई सूचना प्रकाशित नहीं है।");return;}
        for(int i=0;i<notices.length();i++){JSONObject o=notices.optJSONObject(i); if(o!=null)add("📌 "+o.optString("title","सूचना"),o.optString("date","")+ "\\n"+o.optString("message",""),()->{});}
    }
    private void adminLogin(){
        EditText pin=new EditText(this); pin.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_VARIATION_PASSWORD); pin.setHint("Admin PIN");
        new AlertDialog.Builder(this).setTitle("Admin Login").setMessage("प्रारंभिक PIN: 2468 (लॉगिन के बाद इसे बदलें)").setView(pin)
        .setNegativeButton("रद्द",null).setPositiveButton("Login",(d,w)->{if(pin.getText().toString().equals(prefs.getString("pin","2468")))admin();else toast("गलत PIN");}).show();
    }
    private void admin(){shell("Admin Dashboard");
        add("➕  नई सूचना जोड़ें","छात्राओं के लिए सूचना प्रकाशित करें",()->addNotice());
        add("📋  सूचनाएँ देखें","इस मोबाइल में सेव सूचनाएँ",()->showNotices());
        add("🔑  Admin PIN बदलें","डिफॉल्ट PIN बदलें",()->changePin());
        add("ℹ  ऐप की स्थिति","वर्तमान संस्करण की सीमाएँ",()->new AlertDialog.Builder(this).setTitle("ऐप स्थिति").setMessage("यह संस्करण इस डिवाइस में सूचनाएँ सेव करता है। दूसरे मोबाइलों पर अपने-आप अपडेट नहीं होगा। इसके लिए ऑनलाइन बैकएंड आवश्यक है।").setPositiveButton("ठीक है",null).show());
    }
    private void addNotice(){
        LinearLayout form=new LinearLayout(this); form.setOrientation(1); EditText title=field("सूचना का शीर्षक"), msg=field("सूचना का पूरा विवरण"); msg.setMinLines(4); msg.setGravity(Gravity.TOP);
        form.addView(title); form.addView(msg);
        new AlertDialog.Builder(this).setTitle("नई सूचना").setView(form).setNegativeButton("रद्द",null).setPositiveButton("सेव करें",(d,w)->{
            String a=title.getText().toString().trim(), b=msg.getText().toString().trim(); if(a.isEmpty()||b.isEmpty()){toast("शीर्षक और विवरण भरें");return;}
            JSONObject o=new JSONObject(); try{o.put("title",a);o.put("message",b);o.put("date",java.text.DateFormat.getDateInstance().format(new java.util.Date())); notices.put(o);saveNotices();toast("सूचना सेव हो गई");admin();}catch(Exception e){toast("सेव नहीं हो सकी");}
        }).show();
    }
    private void changePin(){EditText p=field("नया PIN (कम से कम 4 अंक)"); p.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_VARIATION_PASSWORD);
        new AlertDialog.Builder(this).setTitle("PIN बदलें").setView(p).setNegativeButton("रद्द",null).setPositiveButton("बदलें",(d,w)->{String s=p.getText().toString();if(s.length()<4)toast("कम से कम 4 अंक रखें");else{prefs.edit().putString("pin",s).apply();toast("PIN बदल गया");admin();}}).show();}
    private EditText field(String hint){EditText e=new EditText(this);e.setHint(hint);e.setTextSize(15);return e;}
    private void paragraph(String s){TextView t=txt(s,15,dark,false);t.setPadding(dp(16),dp(17),dp(16),dp(17));t.setBackground(bg(Color.WHITE,14));body.addView(t);}
    private Button btn(String s){Button b=new Button(this);b.setText(s);b.setTextColor(Color.WHITE);b.setBackground(bg(green,12));return b;}
    private TextView txt(String s,int size,int color,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);return t;}
    private android.graphics.drawable.GradientDrawable bg(int color,int radius){android.graphics.drawable.GradientDrawable d=new android.graphics.drawable.GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;}
    private int dp(int n){return (int)(n*getResources().getDisplayMetrics().density+.5f);}
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_LONG).show();}
}
