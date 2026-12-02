package com.pixelfighters.game;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.webkit.*;
public class MainActivity extends Activity {
 private WebView game;
 private static final String HOST="pixel-fighters-v2-771.onrender.com";
 @Override public void onCreate(Bundle state){super.onCreate(state);getWindow().addFlags(128);game=new WebView(this);game.getSettings().setJavaScriptEnabled(true);game.getSettings().setDomStorageEnabled(true);game.getSettings().setAllowFileAccess(false);game.getSettings().setAllowContentAccess(false);game.getSettings().setCacheMode(WebSettings.LOAD_NO_CACHE);game.setWebViewClient(new WebViewClient(){@Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){return !"https".equals(r.getUrl().getScheme())||!HOST.equals(r.getUrl().getHost());}});setContentView(game);immersive();game.loadUrl("https://"+HOST+"/");}
 private void immersive(){getWindow().getDecorView().setSystemUiVisibility(5894);}
 @Override public void onWindowFocusChanged(boolean focus){super.onWindowFocusChanged(focus);if(focus)immersive();}
 @Override protected void onDestroy(){game.destroy();super.onDestroy();}
}