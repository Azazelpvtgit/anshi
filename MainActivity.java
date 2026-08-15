package com.timeflow.app;

import android.app.*;import android.os.*;import android.content.*;import android.webkit.*;import android.graphics.Color;import androidx.annotation.Nullable;

public class MainActivity extends Activity{
 WebView web;
 @Override public void onCreate(Bundle b){super.onCreate(b);getWindow().setStatusBarColor(Color.rgb(23,25,31));getWindow().setNavigationBarColor(Color.rgb(23,25,31));web=new WebView(this);web.setBackgroundColor(Color.rgb(23,25,31));web.setWebViewClient(new WebViewClient());WebSettings s=web.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);web.addJavascriptInterface(new Bridge(this),"AndroidBridge");setContentView(web);web.loadUrl("file:///android_asset/index.html");}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}
class Bridge{
 final Context c; Bridge(Context c){this.c=c; if(Build.VERSION.SDK_INT>=33)((android.app.Activity)c).requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},42);}
 @JavascriptInterface public void schedule(String id,String text,long when){Intent i=new Intent(c,ReminderReceiver.class);i.putExtra("text",text);i.putExtra("id",id);PendingIntent p=PendingIntent.getBroadcast(c,id.hashCode(),i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);if(a!=null)a.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,when,p);}
 @JavascriptInterface public void cancel(String id){Intent i=new Intent(c,ReminderReceiver.class);PendingIntent p=PendingIntent.getBroadcast(c,id.hashCode(),i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);if(a!=null)a.cancel(p);}
}
