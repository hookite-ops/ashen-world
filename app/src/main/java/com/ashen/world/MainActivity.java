package com.ashen.world;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
public class MainActivity extends Activity {
 WebView game;
 void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onCreate(Bundle b){super.onCreate(b); immersive(); game=new WebView(this); game.setBackgroundColor(0xff090e16); game.getSettings().setJavaScriptEnabled(true); game.getSettings().setDomStorageEnabled(true); game.getSettings().setAllowFileAccess(false); setContentView(game); game.loadUrl("file:///android_asset/index.html");}
 @Override public void onWindowFocusChanged(boolean f){super.onWindowFocusChanged(f);if(f)immersive();}
 @Override protected void onPause(){super.onPause();game.onPause();}
 @Override protected void onResume(){super.onResume();if(game!=null)game.onResume();}
}